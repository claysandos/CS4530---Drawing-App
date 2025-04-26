package com.example.network.service

import com.example.network.model.User
import com.example.network.repository.UserRepository
import java.util.UUID

class UserService(private val userRepo: com.example.network.repository.UserRepository) {
    fun findAll(): List<User> = userRepo.findAll()

    fun findById(id: String): User? = userRepo.findById(UUID.fromString(id))

    fun findByUsername(username: String): User? = userRepo.findByUsername(username)

    fun save(user: User): User? {
        val exists = userRepo.findByUsername(user.username)
        return if (exists == null) {
            userRepo.save(user)
            user
        } else null
    }
}