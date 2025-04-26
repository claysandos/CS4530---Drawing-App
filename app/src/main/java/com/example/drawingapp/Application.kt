package com.example.drawingapp

import android.util.Log
import com.example.plugins.configureRouting
import com.example.plugins.configureSecurity
import com.example.plugins.configureSerialization
import com.example.repository.UserRepository
import com.example.repository.ImageRepository
import com.example.service.JwtService
import com.example.service.UserService
import io.ktor.server.application.*
import io.ktor.server.config.tryGetString
import io.ktor.server.engine.*
import io.ktor.server.netty.*

fun main() {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    val str = environment.config.property("jwt.issuer").getString()
    Log.d("APPLICATION JWT","JWT fetch: $str")
    val userRepo   = UserRepository()
    val userSvc    = UserService(userRepo)
    val jwtService = JwtService(this, userSvc)
    val imageRepo  = ImageRepository("uploads")

    configureSerialization()
    configureSecurity(jwtService)
    configureRouting(jwtService, userSvc, imageRepo)
}