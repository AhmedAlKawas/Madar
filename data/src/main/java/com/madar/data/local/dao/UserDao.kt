package com.madar.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.madar.data.entity.UserEntity

@Dao
interface UserDao {

    @Query("Select * From users_table")
    suspend fun getAllUsers(): List<UserEntity>

    @Insert
    suspend fun insertUser(userEntity: UserEntity)

}