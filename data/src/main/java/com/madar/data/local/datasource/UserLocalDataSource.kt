package com.madar.data.local.datasource

import com.madar.data.entity.UserEntity

interface UserLocalDataSource {

    suspend fun insertUser(userEntity: UserEntity)

    suspend fun getAllUsers(): List<UserEntity>

}