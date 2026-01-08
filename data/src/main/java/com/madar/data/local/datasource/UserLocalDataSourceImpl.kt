package com.madar.data.local.datasource

import com.madar.data.entity.UserEntity
import com.madar.data.local.dao.UserDao
import javax.inject.Inject

class UserLocalDataSourceImpl @Inject constructor(private val userDao: UserDao) :
    UserLocalDataSource {

    override suspend fun insertUser(userEntity: UserEntity) = userDao.insertUser(userEntity)

    override suspend fun getAllUsers() = userDao.getAllUsers()

}