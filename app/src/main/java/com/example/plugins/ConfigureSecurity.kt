package com.example.plugins

import com.example.service.JwtService
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity(jwtService: JwtService) {
    install(Authentication) {
        jwt {
            realm    = jwtService.jwtRealm
            verifier(jwtService.jwtVerifier)
            validate { cred -> jwtService.customValidator(cred) }
        }
    }
}