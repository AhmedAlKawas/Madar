package com.madar.domain.usecases

import com.madar.domain.User
import com.madar.domain.repository.UserRepository
import javax.inject.Inject

class InsertUser @Inject constructor(private val repository: UserRepository) {

    suspend operator fun invoke(user: User) {

        repository.insertUser(user)

    }

}