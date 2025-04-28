package com.example.network.model

import java.util.UUID

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * Data class representing a user in the server
 */
data class User(
    val id: UUID,
    val username: String,
    val hashedPassword: String //bcrypt so it includes salt, etc
)