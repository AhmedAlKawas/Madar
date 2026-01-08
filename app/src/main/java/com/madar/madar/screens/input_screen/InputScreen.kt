package com.madar.madar.screens.input_screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.madar.domain.User
import com.madar.domain.enums.Gender

@Composable
fun InputScreen(modifier: Modifier = Modifier, viewModel: InputScreenViewModel = hiltViewModel()) {

    LaunchedEffect(Unit) {

        viewModel.insertUser(
            User(
                name = "Ahmed",
                age = 29,
                jobTitle = "Senior Android Developer",
                gender = Gender.MALE
            )
        )

    }

}