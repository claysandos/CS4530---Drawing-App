package com.example.network.routing.request

import kotlinx.serialization.Serializable
import com.example.network.model.User
import com.example.network.util.hashPassword
import java.util.UUID

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * Data class representing a request to create a user in the server
 */
@Serializable
data class UserRequest(
    val username: String,
    val password: String
) {
    fun toModel(): User = User(
        id = UUID.randomUUID(),
        username = username,
        hashedPassword = hashPassword(password)
    )
}
