package com.example.service


import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.example.routing.request.LoginRequest
import io.ktor.server.application.Application
import io.ktor.server.auth.jwt.JWTCredential
import io.ktor.server.auth.jwt.JWTPrincipal
import at.favre.lib.crypto.bcrypt.BCrypt
import java.util.Date

class JwtService(
    private val app: Application,
    private val userService: UserService
) {
    private val config = app.environment.config
    private val secret   = config.property("jwt.secret").getString()
    private val issuer   = config.property("jwt.issuer").getString()
    private val audience = config.property("jwt.audience").getString()
    val realm = config.property("jwt.realm").getString()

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
