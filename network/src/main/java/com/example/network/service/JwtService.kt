package com.example.network.service

import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.example.network.routing.request.LoginRequest
import io.ktor.server.auth.jwt.JWTCredential
import io.ktor.server.auth.jwt.JWTPrincipal
import at.favre.lib.crypto.bcrypt.BCrypt
import java.util.Date

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * JWTService class to handle various services in the server
 */
class JwtService(
    private val secret: String,
    private val issuer: String,
    private val audience: String,
    private val realm: String,
    private val userService: UserService
) {
    val jwtRealm = realm

    val jwtVerifier: JWTVerifier =
        JWT.require(Algorithm.HMAC256(secret))
            .withAudience(audience)
            .withIssuer(issuer)
            .build()

    fun createJwtToken(login: LoginRequest): String? {
        val user = userService.findByUsername(login.username)
        return if (user != null && BCrypt.verifyer()
                .verify(login.password.toCharArray(), user.hashedPassword)
                .verified
        ) {
            JWT.create()
                .withAudience(audience)
                .withIssuer(issuer)
                .withClaim("username", login.username)
                .withExpiresAt(Date(System.currentTimeMillis() + 3_600_000))
                .sign(Algorithm.HMAC256(secret))
        } else null
    }

    fun customValidator(cred: JWTCredential): JWTPrincipal? {
        val username = cred.payload.getClaim("username").asString()
        val user = userService.findByUsername(username)
        return if (user != null && cred.payload.audience.contains(audience))
            JWTPrincipal(cred.payload)
        else null
    }
}
