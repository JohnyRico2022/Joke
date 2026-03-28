package ru.nikita.jokesapp.ui

import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.nikita.jokesapp.data.JokeResponse
import ru.nikita.jokesapp.viewmodel.JokesViewModel
import ru.nikita.jokesapp.viewmodel.JokesViewModelFactory


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JokesScreen(
    category: String,
    onBackClick: () -> Unit
) {
    val viewModel: JokesViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = JokesViewModelFactory(category)
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = getCategoryEmoji(category),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = getCategoryName(category),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                uiState.error != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "😕 Ошибка",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = uiState.error!!,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.loadJoke() }) {
                            Text("Попробовать снова")
                        }
                    }
                }

                uiState.joke != null -> {
                    JokeCard(
                        joke = uiState.joke!!,
                        allShown = uiState.allShown,
                        remaining = uiState.remaining,
                        onSwipeLeft = {
                            if (!uiState.allShown) {
                                viewModel.loadJoke()
                            }
                        },
                        onResetClick = {
                            viewModel.resetProgress()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun JokeCard(
    joke: JokeResponse,
    allShown: Boolean,
    remaining: Int,
    onSwipeLeft: () -> Unit,
    onResetClick: () -> Unit
) {
    var offsetX by remember { mutableStateOf(0f) }
    val swipeThreshold = 300f

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Карточка с шуткой
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            if (offsetX < -swipeThreshold) {
                                onSwipeLeft()
                            }
                            offsetX = 0f
                        },
                        onHorizontalDrag = { _, dragAmount ->
                            if (!allShown) {
                                offsetX += dragAmount
                            }
                        }
                    )
                },
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = joke.text,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    if (!allShown && remaining > 0) {
                        Text(
                            text = "📊 Осталось шуток: $remaining",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (!allShown) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "👈 Свайпни влево за следующей!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Если все шутки показаны
        if (allShown) {
            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "😅 Все шутки показаны!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = onResetClick) {
                        Text("🔄 Сбросить прогресс")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Подсказка
        Text(
            text = if (!allShown) "Свайпай ← за новой шуткой" else "",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

fun getCategoryEmoji(category: String): String = when (category) {
    "NORRIS" -> "🥋"
    "STATHAM" -> "🥊"
    "IT" -> "💻"
    "RANDOM" -> "🎲"
    else -> "🃏"
}

fun getCategoryName(category: String): String = when (category) {
    "NORRIS" -> "Чаки Норрис"
    "STATHAM" -> "Джейсон Стетхем"
    "IT" -> "IT-шутки"
    "RANDOM" -> "Случайная"
    else -> "Шутки"
}