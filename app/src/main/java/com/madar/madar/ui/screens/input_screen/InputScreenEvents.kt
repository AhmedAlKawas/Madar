package com.madar.madar.ui.screens.input_screen

sealed interface InputScreenEvents {

    data object UserSavedSuccessfully : InputScreenEvents

    data object UserSavingFailed : InputScreenEvents

}