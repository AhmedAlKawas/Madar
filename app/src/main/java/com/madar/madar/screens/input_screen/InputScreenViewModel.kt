package com.madar.madar.screens.input_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madar.domain.User
import com.madar.domain.usecases.InsertUser
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class InputScreenViewModel @Inject constructor(private val insertUserUseCase: InsertUser) : ViewModel() {

    fun insertUser(user: User){

        viewModelScope.launch {

            insertUserUseCase(user)

        }

    }

}