package com.madar.madar.di

import com.madar.data.local.datasource.UserLocalDataSource
import com.madar.data.repository.UserRepositoryImpl
import com.madar.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepo(userDataSource: UserLocalDataSource): UserRepository =
        UserRepositoryImpl(dataSource = userDataSource)

}