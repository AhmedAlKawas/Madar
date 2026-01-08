package com.madar.madar.di

import com.madar.domain.repository.UserRepository
import com.madar.domain.usecases.GetAllUsers
import com.madar.domain.usecases.InsertUser
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideInsertUserUseCase(repository: UserRepository): InsertUser {
        return InsertUser(repository)
    }

    @Provides
    @Singleton
    fun provideGetAllUsersUseCase(repository: UserRepository): GetAllUsers {
        return GetAllUsers(repository)
    }

}