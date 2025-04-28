package com.example.network.repository

import com.example.network.model.User

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * UserRepository class to:
 * - Store all users in the server
 * - Find a user in the server by username
 * - Save a user in the server
 */
class UserRepository {
    // Actual list of users
    private val users = mutableListOf<User>()

    /**
     * Function to find a user in the server by username
     *
     * @param username - username to find a user by in the server
     * @return the user if it exists
     */
    fun findByUsername(username: String): User? = users.firstOrNull { it.username == username }

    /**
     * Function to save a user to the server
     *
     * @param user - User to save in the server
     * @return a boolean representing if the User was successfully saved to the server
     */
    fun save(user: User): Boolean = users.add(user)
}
