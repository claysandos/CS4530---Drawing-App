package com.example.service

import com.example.model.User
import com.example.repository.UserRepository
import java.util.UUID

class UserService(private val userRepo: UserRepository) {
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