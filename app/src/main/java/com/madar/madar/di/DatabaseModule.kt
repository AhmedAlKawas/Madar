package com.madar.madar.di

import android.content.Context
import androidx.room.Room
import com.madar.data.local.dao.UserDao
import com.madar.data.local.db.AppDatabase
import com.madar.domain.utils.Constants.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext app: Context): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(appDataBase: AppDatabase): UserDao {
        return appDataBase.userDao()
    }

}