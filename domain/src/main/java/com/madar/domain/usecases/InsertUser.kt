package com.madar.domain.usecases

import com.madar.domain.User
import com.madar.domain.repository.UserRepository
import javax.inject.Inject

class InsertUser @Inject constructor(private val repository: UserRepository) {

    suspend operator fun invoke(user: User): Result<Unit> {

        return try {
            repository.insertUser(user)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }

    }

}