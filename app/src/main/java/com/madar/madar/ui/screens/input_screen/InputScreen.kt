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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

    var nameError by remember { mutableStateOf<String?>(null) }
    var ageError by remember { mutableStateOf<String?>(null) }
    var jobError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.eventsFlow.collectLatest { event ->
            when (event) {
                is InputScreenEvents.UserSavedSuccessfully -> {
                    onNavigateToDisplay()
                }

                is InputScreenEvents.UserSavingFailed -> {
                    snackBarHostState.showSnackbar("User saving failed")
                }

                is InputScreenEvents.ValidationError -> {

                    when (event.field) {
                        FieldType.NAME -> nameError = event.error
                        FieldType.AGE -> ageError = event.error
                        FieldType.JOB_TITLE -> jobError = event.error
                    }

                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(text = "User Registration", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = name,
                onValueChange = {
                    viewModel.onNameChange(it)
                    if (nameError != null) nameError = null // Clear error as user types
                },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError != null,
                supportingText = { nameError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = age,
                onValueChange = {
                    viewModel.onAgeChange(it)
                    if (ageError != null) ageError = null // Clear error as user types
                },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = ageError != null,
                supportingText = { ageError?.let { Text(it) } }
            )

            OutlinedTextField(
                value = jobTitle,
                onValueChange = {
                    viewModel.onJobTitleChange(it)
                    if (jobError != null) jobError = null // Clear error as user types
                },
                label = { Text("Job Title") },
                modifier = Modifier.fillMaxWidth(),
                isError = jobError != null,
                supportingText = { jobError?.let { Text(it) } }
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
                enabled = name.isNotBlank() && age.isNotBlank() && jobTitle.isNotBlank()
            ) {
                Text("Save User")
            }

        }
    }
}