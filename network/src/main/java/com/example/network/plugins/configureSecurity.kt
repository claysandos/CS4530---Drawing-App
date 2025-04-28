package com.example.network.plugins

import com.example.network.service.JwtService
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * Function that configures the server security
 */
fun Application.configureSecurity(jwtService: JwtService) {
    install(Authentication) {
        jwt {
            realm = jwtService.jwtRealm
            verifier(jwtService.jwtVerifier)
            validate { cred -> jwtService.customValidator(cred) }
        }
    }
}