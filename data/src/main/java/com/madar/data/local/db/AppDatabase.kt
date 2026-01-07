package com.madar.data.local.db

import androidx.room.Database
import androidx.room.TypeConverters
import com.madar.data.entity.UserEntity
import com.madar.data.local.dao.UserDao
import com.madar.data.local.db.converters.GenderConverter

@Database(entities = [UserEntity::class], version = 1)
@TypeConverters(GenderConverter::class)
abstract class AppDatabase {

    abstract fun userDao(): UserDao

}