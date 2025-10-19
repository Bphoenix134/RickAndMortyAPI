package com.example.rickandmortyapi.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.rickandmortyapi.presentation.viewmodel.CharacterDetailViewModel
import com.example.rickandmortyapi.presentation.viewmodel.state.DetailUiState
import com.example.rickandmortyapi.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    characterId: Int,
    viewModel: CharacterDetailViewModel = hiltViewModel(),
    navController: NavController
) {
    val character by viewModel.character.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadCharacter(characterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.detail_of_character)) },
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
        when (uiState) {
            is DetailUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is DetailUiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text((uiState as DetailUiState.Error).message)
                }
            }
            is DetailUiState.Empty -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.not_data_of_character))
                }
            }
            else -> {
                character?.let { char ->
                    LazyColumn(
                        modifier = Modifier
                            .padding(paddingValues)
                            .padding(16.dp)
                    ) {
                        item {
                            AsyncImage(
                                model = char.image,
                                contentDescription = char.name,
                                modifier = Modifier
                                    .size(200.dp)
                                    .align(Alignment.CenterHorizontally),
                                contentScale = ContentScale.Crop
                            )
                            Text(
                                text = stringResource(R.string.name) + ": ${char.name}",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(stringResource(R.string.status) + ": ${char.status}")
                            Text(stringResource(R.string.species) + ": ${char.species}")
                            Text(stringResource(R.string.type) + ": ${char.type}")
                            Text(stringResource(R.string.sex) + ": ${char.gender}")
                            Text(stringResource(R.string.origin) + ": ${char.origin.name}")
                            Text(stringResource(R.string.location) + ": ${char.location.name}")
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(stringResource(R.string.episode) + ":", style = MaterialTheme.typography.titleMedium)
                        }
                        items(char.episode.size) { index ->
                            Text("- ${char.episode[index]}")
                        }
                    }
                }
            }
        }
    }
}