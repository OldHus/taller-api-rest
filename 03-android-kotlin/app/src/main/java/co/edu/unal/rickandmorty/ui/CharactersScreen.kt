package co.edu.unal.rickandmorty.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.edu.unal.rickandmorty.data.Character
import co.edu.unal.rickandmorty.data.LoggedRequest
import co.edu.unal.rickandmorty.data.RequestLog
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(viewModel: CharactersViewModel = viewModel()) {
    // Se redibuja cada vez que cambia el estado o llega una petición nueva
    val state by viewModel.state.collectAsState()
    val requests by RequestLog.items.collectAsState()
    var showRequests by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        containerColor = Colores.Fondo,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Colores.Fondo,
                    titleContentColor = Colores.Texto
                ),
                title = {
                    Column {
                        Text("Rick and Morty", fontWeight = FontWeight.Bold)
                        Text(
                            "GET rickandmortyapi.com/api/character",
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Monospace,
                            color = Colores.Suave
                        )
                    }
                }
            )
        },
        bottomBar = {
            RequestPanel(
                requests = requests,
                expanded = showRequests,
                onToggle = { showRequests = !showRequests }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            // Qué mostrar según el estado
            when {
                state.isLoading -> CircularProgressIndicator(color = Colores.Vivo)

                state.error != null && state.characters.isEmpty() -> ErrorMessage(
                    message = state.error ?: "",
                    onRetry = { viewModel.loadCharacters() }
                )

                else -> LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 160.dp),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Text(
                            "${state.characters.size} de ${state.total} personajes",
                            color = Colores.Suave,
                            fontSize = 14.sp
                        )
                    }
                    // Una tarjeta por personaje
                    items(state.characters, key = { it.id }) { character ->
                        CharacterCard(character)
                    }
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        LoadMoreFooter(state = state, onLoadMore = { viewModel.loadMore() })
                    }
                }
            }
        }
    }
}

// Tarjeta de un personaje: foto, estado, nombre y especie
@Composable
fun CharacterCard(character: Character) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Colores.Panel),
        modifier = Modifier.border(1.dp, Colores.Linea, RoundedCornerShape(16.dp))
    ) {
        Box {
            // Coil descarga la imagen desde la URL del JSON
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(Colores.Linea)
            )
            StatusPill(
                status = character.status,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
            )
        }
        Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = character.name,
                color = Colores.Texto,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(text = character.species, color = Colores.Suave, fontSize = 13.sp)
        }
    }
}

// Etiqueta de estado sobre la foto
@Composable
fun StatusPill(status: String, modifier: Modifier = Modifier) {
    val dot = when (status.lowercase()) {
        "alive" -> Colores.Vivo
        "dead" -> Colores.Muerto
        else -> Colores.Suave
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(Color(0xC80B1424), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Box(Modifier.size(8.dp).background(dot, CircleShape))
        Spacer(Modifier.width(6.dp))
        Text(status, color = Colores.Texto, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

// Botón para pedir la siguiente página
@Composable
fun LoadMoreFooter(state: CharactersState, onLoadMore: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        when {
            state.isLoadingMore -> CircularProgressIndicator(color = Colores.Vivo)
            state.error != null -> ErrorMessage(message = state.error ?: "", onRetry = onLoadMore)
            state.nextPage != null -> Button(
                onClick = onLoadMore,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Colores.Vivo,
                    contentColor = Colores.Oscuro
                )
            ) {
                Text("Cargar más (página ${state.nextPage})", fontWeight = FontWeight.Bold)
            }
            else -> Text("No hay más personajes", color = Colores.Suave)
        }
    }
}

// Mensaje de error con opción de reintentar
@Composable
fun ErrorMessage(message: String, onRetry: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(24.dp)
    ) {
        Text(
            "Algo salió mal: $message",
            color = Colores.Muerto,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.size(12.dp))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = Colores.Vivo,
                contentColor = Colores.Oscuro
            )
        ) { Text("Reintentar", fontWeight = FontWeight.Bold) }
    }
}

// Panel inferior con las peticiones realizadas
@Composable
fun RequestPanel(requests: List<LoggedRequest>, expanded: Boolean, onToggle: () -> Unit) {
    Surface(color = Colores.Terminal) {
        Column(Modifier.navigationBarsPadding()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Text(
                    "Requests (${requests.size})",
                    color = Colores.Texto,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    if (expanded) "Ocultar" else "Ver",
                    color = Colores.Vivo,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            if (expanded) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 180.dp)
                        .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (requests.isEmpty()) {
                        item {
                            Text("Todavía nada.", color = Colores.Suave, fontSize = 12.sp)
                        }
                    }
                    items(requests, key = { it.id }) { RequestRow(it) }
                }
            }
        }
    }
}

// Una fila: código, método, ruta y tiempo
@Composable
fun RequestRow(request: LoggedRequest) {
    val code = request.code
    val ok = code != null && code in 200..299
    val color = if (ok) Colores.Vivo else Colores.Muerto
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = code?.toString() ?: "ERR", // ERR si no hubo respuesta
            color = color,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .widthIn(min = 40.dp)
                .background(color.copy(alpha = 0.14f), RoundedCornerShape(6.dp))
                .padding(horizontal = 6.dp, vertical = 2.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = "${request.method} ${request.url.removePrefix("https://rickandmortyapi.com")}",
            color = Colores.Texto,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            "${request.millis} ms",
            color = Colores.Suave,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp
        )
    }
}