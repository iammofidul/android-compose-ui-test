package com.flingo.integration_test.data.repository

import com.flingo.integration_test.data.model.User

class AuthRepository {
    private val validUsername = "admin"
    private val validPassword = "12345"

    suspend fun login(username: String, password: String): Result<Boolean> {
        return try {
            if (username == validUsername && password == validPassword) {
                Result.success(true)
            } else {
                Result.failure(Exception("Invalid credentials"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

