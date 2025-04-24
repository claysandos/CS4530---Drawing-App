package com.example.routing.request

import kotlinx.serialization.Serializable
import com.example.model.User
import com.example.util.hashPassword
import java.util.UUID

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
