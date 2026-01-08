package com.madar.data.repository

import com.madar.data.local.datasource.UserLocalDataSource
import com.madar.data.mappers.toDomain
import com.madar.data.mappers.toEntity
import com.madar.domain.User
import com.madar.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val dataSource: UserLocalDataSource) :
    UserRepository {

    override suspend fun insertUser(user: User) {
        return dataSource.insertUser(user.toEntity())
    }

    override suspend fun getAllUsers(): List<User> {
        return dataSource.getAllUsers().map { userEntity -> userEntity.toDomain() }
    }
}