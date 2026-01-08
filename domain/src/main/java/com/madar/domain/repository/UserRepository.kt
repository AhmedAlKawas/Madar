package com.madar.domain.repository

import com.madar.domain.User

interface UserRepository {

    suspend fun insertUser(user: User)

    suspend fun getAllUsers(): List<User>

}