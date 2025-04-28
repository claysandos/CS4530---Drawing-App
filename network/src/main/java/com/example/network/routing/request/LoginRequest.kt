package com.example.network.routing.request

import kotlinx.serialization.Serializable

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * Data class representing a request to log in to the server
 */
@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)