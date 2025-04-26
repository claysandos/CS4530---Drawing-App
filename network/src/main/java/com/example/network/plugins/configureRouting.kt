package com.example.network.plugins

import com.example.network.repository.ImageRepository
import com.example.network.routing.request.LoginRequest
import com.example.network.routing.request.UserRequest
import com.example.network.service.JwtService
import com.example.network.service.UserService
import io.ktor.http.*
import io.ktor.http.content.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting(
    jwtService: JwtService,
    userService: UserService,
    imageRepo: ImageRepository
) {
    routing {
        route("/api") {
            route("/auth"){
                // SIGN UP
                post("/signup") {
                    val req = call.receive<UserRequest>()
                    val created = userService.save(req.toModel())
                    if (created != null) {

                        call.response.header("id", created.id.toString())
                        call.respond(HttpStatusCode.Created)
                    } else {
                        call.respond(HttpStatusCode.BadRequest, "Username already exists")
                    }
                }

                // LOGIN → JWT token
                post("/login") {
                    val login = call.receive<LoginRequest>()
                    val token = jwtService.createJwtToken(login)
                    if (token != null) {
                        call.respond(mapOf("token" to token))
                    } else {
                        call.respond(HttpStatusCode.Unauthorized, "Invalid credentials")
                    }
                }
            }

            authenticate {
                route("/images") {
                    get {
                        val principal = call.principal<JWTPrincipal>()!!
                        val user = principal.payload.getClaim("username").asString()
                        val files = imageRepo.list(user)
                        call.respond(files)
                    }

                    // single file download
                    get("/{filename}") {
                        val principal = call.principal<JWTPrincipal>()!!
                        val user = principal.payload.getClaim("username").asString()
                        val filename = call.parameters["filename"]!!
                        val file = imageRepo.serve(user, filename)
                        if (file != null) {
                            call.respondFile(file)
                        } else {
                            call.respond(HttpStatusCode.NotFound, "File not found")
                        }
                    }

                    // upload
                    post("/{filename}") {
                        val principal = call.principal<JWTPrincipal>()!!
                        val user = principal.payload.getClaim("username").asString()
                        val filename = call.parameters["filename"]!!

                        call.receiveMultipart().forEachPart { part ->
                            when (part) {
                                is PartData.FileItem -> {
                                    imageRepo.save(user, filename, part)
                                }
                                else -> { }
                            }
                            part.dispose()
                        }
                        call.respond(HttpStatusCode.Created)
                    }
                }
            }
        }
    }
}