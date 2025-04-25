package com.example

import com.example.plugins.configureRouting
import com.example.plugins.configureSecurity
import com.example.plugins.configureSerialization
import com.example.repository.UserRepository
import com.example.repository.ImageRepository
import com.example.service.JwtService
import com.example.service.UserService
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*

fun main() {
    embeddedServer(Netty,
        port = 8080,
        host = "0.0.0.0",
        module = Application::module
    ).start(wait = true)
}

fun Application.module() {
    val userRepo   = UserRepository()
    val userSvc    = UserService(userRepo)
    val jwtService = JwtService(this, userSvc)
    val imageRepo  = ImageRepository("uploads")

    configureSerialization()
    configureSecurity(jwtService)
    configureRouting(jwtService, userSvc, imageRepo)
}