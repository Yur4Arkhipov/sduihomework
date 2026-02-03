package com.example.sduihomework.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.sduihomework.dto.SduiElement
import com.example.sduihomework.service.SduiService
import kotlinx.coroutines.launch
import androidx.core.graphics.toColorInt

@Composable
fun SduiScreen(
    sduiService: SduiService,
    modifier: Modifier = Modifier
) {
    var elements by remember { mutableStateOf<List<SduiElement>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                isLoading = true
                elements = sduiService.getSduiElements()
                error = null
            } catch (e: Exception) {
                error = "Ошибка загрузки: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        when {
            isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            error != null -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = error ?: "Неизвестная ошибка",
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = {
                        scope.launch {
                            try {
                                isLoading = true
                                elements = sduiService.getSduiElements()
                                error = null
                            } catch (e: Exception) {
                                error = "Ошибка загрузки: ${e.message}"
                            } finally {
                                isLoading = false
                            }
                        }
                    }) {
                        Text("Повторить")
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(elements) { element ->
                        SduiElementView(
                            element = element,
                            onButtonClick = { action ->
                                when (action) {
                                    "show_toast" -> {
                                        Toast.makeText(
                                            context,
                                            "Кнопка нажата!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SduiElementView(
    element: SduiElement,
    onButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    when (element) {
        is SduiElement.TextElement -> {
            TextElementView(element = element, modifier = modifier)
        }
        is SduiElement.ImageElement -> {
            ImageElementView(element = element, modifier = modifier)
        }
        is SduiElement.ButtonElement -> {
            ButtonElementView(
                element = element,
                onClick = onButtonClick,
                modifier = modifier
            )
        }
    }
}

@Composable
fun TextElementView(
    element: SduiElement.TextElement,
    modifier: Modifier = Modifier
) {
    val color = remember(element.color) {
        element.color?.let { colorString ->
            try {
                Color(colorString.toColorInt())
            } catch (_: Exception) {
                null
            }
        }
    } ?: MaterialTheme.colorScheme.onBackground

    Text(
        text = element.text,
        fontSize = (element.fontSize ?: 16).sp,
        color = color,
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun ImageElementView(
    element: SduiElement.ImageElement,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height((element.height ?: 200).dp),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = element.url,
                contentDescription = element.contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun ButtonElementView(
    element: SduiElement.ButtonElement,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = remember(element.backgroundColor) {
        element.backgroundColor?.let { colorString ->
            try {
                Color(colorString.toColorInt())
            } catch (_: Exception) {
                null
            }
        }
    } ?: MaterialTheme.colorScheme.primary

    Button(
        onClick = { onClick(element.action ?: "") },
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Text(text = element.text)
    }
}