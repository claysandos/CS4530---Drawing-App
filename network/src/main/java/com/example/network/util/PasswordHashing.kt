package com.example.network.util

import at.favre.lib.crypto.bcrypt.BCrypt
import kotlin.text.toCharArray

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * Class to hash user passwords for the server
 */
fun hashPassword(password: String): String =
    BCrypt.withDefaults().hashToString(14, password.toCharArray())