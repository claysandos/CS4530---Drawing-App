package com.example.network.repository

import com.example.network.model.User
import java.util.UUID

/**
 * In-memory user store.
 */
class UserRepository {
    private val users = mutableListOf<User>()

    fun findAll(): List<User> = users

    fun findById(id: UUID): User? = users.firstOrNull { it.id == id }

    fun findByUsername(username: String): User? = users.firstOrNull { it.username == username }

    fun save(user: User): Boolean = users.add(user)
}
