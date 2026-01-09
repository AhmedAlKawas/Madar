package com.madar.madar.ui.screens.input_screen

sealed interface InputScreenEvents {

    data object UserSavedSuccessfully : InputScreenEvents

    data object UserSavingFailed : InputScreenEvents

    data class ValidationError(val field: FieldType, val error: String) : InputScreenEvents

}

enum class FieldType { NAME, AGE, JOB_TITLE }