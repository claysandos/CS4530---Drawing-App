package com.example.routing.request

import kotlinx.serialization.Serializable

/**
 * For login
 */
@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)