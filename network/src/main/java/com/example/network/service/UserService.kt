package com.example.network.service

import com.example.network.model.User

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * UserService class to handle various user services in the server
 */
class UserService(private val userRepo: com.example.network.repository.UserRepository) {
    fun findByUsername(username: String): User? = userRepo.findByUsername(username)

    fun save(user: User): User? {
        val exists = userRepo.findByUsername(user.username)
        return if (exists == null) {
            userRepo.save(user)
            user
        } else null
    }
}