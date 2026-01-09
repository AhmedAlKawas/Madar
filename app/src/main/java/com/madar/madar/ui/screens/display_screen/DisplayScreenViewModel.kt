package com.madar.madar.ui.screens.display_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madar.domain.User
import com.madar.domain.usecases.GetAllUsers
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DisplayScreenViewModel @Inject constructor(private val getAllUsers: GetAllUsers) :
    ViewModel() {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users = _users.asStateFlow()

    init {
        getOrders()
    }

    fun getOrders() {

        viewModelScope.launch {

            try {
                val users = getAllUsers()
                _users.value = users
            } catch (_: Exception) {
                _users.value = emptyList()
            }


        }

    }

}