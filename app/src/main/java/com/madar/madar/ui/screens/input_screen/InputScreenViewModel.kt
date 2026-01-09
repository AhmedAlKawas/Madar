package com.madar.madar.ui.screens.input_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madar.domain.User
import com.madar.domain.enums.Gender
import com.madar.domain.usecases.InsertUser
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class InputScreenViewModel @Inject constructor(private val insertUserUseCase: InsertUser) :
    ViewModel() {

    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    private val _age = MutableStateFlow("")
    val age = _age.asStateFlow()

    private val _jobTitle = MutableStateFlow("")
    val jobTitle = _jobTitle.asStateFlow()

    private val _gender = MutableStateFlow(Gender.MALE)
    val gender = _gender.asStateFlow()

    private val _eventsFlow = MutableSharedFlow<InputScreenEvents>()
    val eventsFlow = _eventsFlow.asSharedFlow()

    fun onNameChange(value: String) {
        _name.value = value
    }

    fun onAgeChange(value: String) {
        _age.value = value
    }

    fun onJobTitleChange(value: String) {
        _jobTitle.value = value
    }

    fun onGenderChange(value: Gender) {
        _gender.value = value
    }

    fun saveUser() {

        viewModelScope.launch {

            if (isUserValid()) {
                val result = insertUserUseCase(
                    User(
                        name = _name.value,
                        age = _age.value.toIntOrNull() ?: 0,
                        jobTitle = _jobTitle.value,
                        gender = _gender.value
                    )
                )

                if (result.isSuccess) {
                    clearFields()
                    _eventsFlow.emit(InputScreenEvents.UserSavedSuccessfully)
                } else {
                    _eventsFlow.emit(InputScreenEvents.UserSavingFailed)
                }
            }

        }

    }

    private suspend fun isUserValid(): Boolean {
        when {
            _name.value.trim().length < 3 -> {
                _eventsFlow.emit(
                    InputScreenEvents.ValidationError(
                        FieldType.NAME,
                        "Name is too short"
                    )
                )
                return false
            }

            _age.value.toIntOrNull() == null || _age.value.toIntOrNull() !in 5..100 -> {
                _eventsFlow.emit(
                    InputScreenEvents.ValidationError(
                        FieldType.AGE,
                        "Enter an age between 5 and 100"
                    )
                )
                return false
            }

            _jobTitle.value.trim().length > 100 -> {
                _eventsFlow.emit(
                    InputScreenEvents.ValidationError(
                        FieldType.JOB_TITLE,
                        "Job title is too long"
                    )
                )
                return false
            }

            else -> return true
        }
    }

    private fun clearFields() {
        _name.value = ""
        _age.value = ""
        _jobTitle.value = ""
        _gender.value = Gender.MALE
    }

}