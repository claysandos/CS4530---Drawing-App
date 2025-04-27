package com.example.network

import com.example.network.plugins.configureRouting
import com.example.network.plugins.configureSecurity
import com.example.network.plugins.configureSerialization
import com.example.network.repository.UserRepository
import com.example.network.repository.ImageRepository
import com.example.network.service.JwtService
import com.example.network.service.UserService
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation

/**
 * Run server:
 * .\gradlew :network:run
 */
fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        module()
    }.start(wait = true)
}

fun Application.module() {
    //val str = environment.config.property("jwt.issuer").getString()
    //Log.d("APPLICATION JWT","JWT fetch: $str")

    val issuer   = environment.config.propertyOrNull("jwt.issuer")?.getString() ?: "http://localhost/"
    val secret   = environment.config.propertyOrNull("jwt.secret")?.getString() ?: "default-secret"
    val audience = environment.config.propertyOrNull("jwt.audience")?.getString() ?: "my-audience"
    val realm = environment.config.propertyOrNull("jwt.realm")?.getString() ?: "My realm"

    val userRepo   = UserRepository()
    val userSvc    = UserService(userRepo)
    val jwtService = JwtService(issuer, secret, audience, realm, userSvc)
    val imageRepo  = ImageRepository("uploads")

    configureSerialization()
    configureSecurity(jwtService)
    configureRouting(jwtService, userSvc, imageRepo)
}