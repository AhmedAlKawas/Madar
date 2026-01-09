package com.madar.madar.ui.screens.input_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.madar.domain.enums.Gender
import kotlinx.coroutines.flow.collectLatest

@Composable
fun InputScreen(
    modifier: Modifier = Modifier,
    viewModel: InputScreenViewModel = hiltViewModel(),
    onNavigateToDisplay: () -> Unit
) {

    val name by viewModel.name.collectAsState()
    val age by viewModel.age.collectAsState()
    val jobTitle by viewModel.jobTitle.collectAsState()
    val selectedGender by viewModel.gender.collectAsState()

    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.eventsFlow.collectLatest { event ->
            when (event) {
                is InputScreenEvents.UserSavedSuccessfully -> {
                    onNavigateToDisplay()
                }

                is InputScreenEvents.UserSavingFailed -> {
                    snackBarHostState.showSnackbar("User saving failed")
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) }
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(text = "User Registration", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = name,
                onValueChange = { viewModel.onNameChange(it) },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = age,
                onValueChange = { viewModel.onAgeChange(it) },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = jobTitle,
                onValueChange = { viewModel.onJobTitleChange(it) },
                label = { Text("Job Title") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Gender.entries.forEach { gender ->
                    RadioButton(
                        selected = (gender == selectedGender),
                        onClick = { viewModel.onGenderChange(gender) }
                    )
                    Text(text = gender.name)
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }

            Button(
                onClick = { viewModel.saveUser() },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && age.isNotBlank()
            ) {
                Text("Save User")
            }

        }
    }
}