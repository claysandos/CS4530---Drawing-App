package com.example.network.routing

import com.example.network.routing.request.LoginRequest
import com.example.network.routing.request.UserRequest
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.content.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

fun Application.configureRouting(
    jwtService: com.example.network.service.JwtService,
    userService: com.example.network.service.UserService,
    imageRepository: com.example.network.repository.ImageRepository
) {
    install(ContentNegotiation) {
        json()
    }

    routing {
        route("/api") {
            authRoutes(jwtService, userService)
            userRoutes(userService)

            authenticate {
                imageRoutes(imageRepository)
            }
        }
    }
}

fun Route.authRoutes(
    jwtService: com.example.network.service.JwtService,
    userService: com.example.network.service.UserService
) {
    route("/auth") {
        post("/signup") {
            val raw = call.receiveText()
            val req = call.receive<UserRequest>()
            val created = userService.save(req.toModel())
            if (created != null) {
                call.respond(HttpStatusCode.Created)
                //Log.i("AUTH", "User signed up")
            } else {
                call.respond(HttpStatusCode.BadRequest, "Username already exists.")
            }
        }
        post("/login") {
            val req = call.receive<LoginRequest>()
            val token = jwtService.createJwtToken(req)
            if (token != null) {
                //Log.i("AUTH", "User logged in")
                call.respond(mapOf("token" to token))
            } else {
                call.respond(HttpStatusCode.Unauthorized, "Invalid credentials.")
            }
        }


    }
}

fun Route.userRoutes(
    userService: com.example.network.service.UserService
) {
    route("/user") {
        authenticate {
            get("/") {
                val principal = call.principal<JWTPrincipal>()!!
                val username = principal.payload.getClaim("username").asString()
                val user = userService.findByUsername(username)
                if (user != null){
                    //Log.i("AUTH", "User found")
                    call.respond(user)
                }
                else {
                    //Log.i("AUTH", "User NOT found")
                    call.respond(HttpStatusCode.NotFound)
                }
            }
        }
    }
}

fun Route.imageRoutes(
    imageRepository: com.example.network.repository.ImageRepository
) {
    route("/images") {
        get("/") {
            val username = call.principal<JWTPrincipal>()!!.payload.getClaim("username").asString()
            val files = imageRepository.list(username)
            call.respond(files)
        }

        get("/{filename}") {
            val username = call.principal<JWTPrincipal>()!!.payload.getClaim("username").asString()
            val filename = call.parameters["filename"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val file = imageRepository.serve(username, filename)
            if (file != null) {
                //Log.d("IMAGES", "Image found")
                call.respondFile(file)
            }
            else {
                //Log.d("IMAGES", "Image NOT found")
                call.respond(HttpStatusCode.NotFound)
            }
        }

        post("/{filename}") {
            val username = call.principal<JWTPrincipal>()!!.payload.getClaim("username").asString()
            val filename = call.parameters["filename"] ?: return@post call.respond(HttpStatusCode.BadRequest)
            val multipart = call.receiveMultipart()
            multipart.forEachPart { part ->
                if (part is PartData.FileItem) {
                    imageRepository.save(username, filename, part)
                }
                part.dispose()
            }
            call.respond(HttpStatusCode.Created)
        }
    }
}