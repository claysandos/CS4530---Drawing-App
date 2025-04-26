package com.example.network.routing.request

import kotlinx.serialization.Serializable

/**
 * For login
 */
@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)