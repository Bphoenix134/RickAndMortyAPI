package com.example.rickandmortyapi.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.rickandmortyapi.R
import com.example.rickandmortyapi.presentation.viewmodel.CharacterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    viewModel: CharacterViewModel = hiltViewModel(),
    navController: NavController
) {
    var selectedStatus by remember { mutableStateOf(viewModel.statusFilter.value) }
    var selectedGender by remember { mutableStateOf(viewModel.genderFilter.value) }
    var speciesInput by remember { mutableStateOf(viewModel.speciesFilter.value ?: "") }
    var typeInput by remember { mutableStateOf(viewModel.typeFilter.value ?: "") }

    val statusOptions = listOf(null, "alive", "dead", "unknown")
    val genderOptions = listOf(null, "male", "female", "genderless", "unknown")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { stringResource(R.string.filters) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = { }
            ) {
                TextField(
                    value = selectedStatus ?: stringResource(R.string.any),
                    onValueChange = {},
                    readOnly = true,
                    label = { stringResource(R.string.status) },
                    modifier = Modifier.fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = false,
                    onDismissRequest = {  }
                ) {
                    statusOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option ?: stringResource(R.string.any)) },
                            onClick = { selectedStatus = option }
                        )
                    }
                }
            }

            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = {  }
            ) {
                TextField(
                    value = selectedGender ?: stringResource(R.string.any),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Пол") },
                    modifier = Modifier.fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = false,
                    onDismissRequest = { }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option ?: stringResource(R.string.any)) },
                            onClick = { selectedGender = option }
                        )
                    }
                }
            }

            TextField(
                value = speciesInput,
                onValueChange = { speciesInput = it },
                label = { Text(stringResource(R.string.species)) },
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = typeInput,
                onValueChange = { typeInput = it },
                label = { Text(stringResource(R.string.type)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.updateFilters(
                        status = selectedStatus,
                        species = if (speciesInput.isBlank()) null else speciesInput,
                        type = if (typeInput.isBlank()) null else typeInput,
                        gender = selectedGender
                    )
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.apply))
            }
        }
    }
}