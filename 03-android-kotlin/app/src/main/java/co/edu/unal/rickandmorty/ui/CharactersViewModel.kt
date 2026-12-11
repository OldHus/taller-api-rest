package co.edu.unal.rickandmorty.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.unal.rickandmorty.data.Character
import co.edu.unal.rickandmorty.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Lo que la pantalla necesita para dibujarse
data class CharactersState(
    val characters: List<Character> = emptyList(),
    val total: Int = 0,
    val nextPage: Int? = 1, // null si no hay más páginas
    val isLoading: Boolean = true,
    val isLoadingMore: Boolean = false,
    val error: String? = null
)

class CharactersViewModel : ViewModel() {

    // Estado que observa la pantalla
    private val _state = MutableStateFlow(CharactersState())
    val state: StateFlow<CharactersState> = _state.asStateFlow()

    // Pide la primera página al abrir la pantalla
    init {
        loadCharacters()
    }

    fun loadCharacters() = fetch(page = 1, reset = true)

    // Pide la siguiente página
    fun loadMore() {
        val current = _state.value
        val page = current.nextPage ?: return
        if (current.isLoading || current.isLoadingMore) return // evita peticiones repetidas
        fetch(page = page, reset = false)
    }

    // Hace la petición y actualiza el estado con el resultado
    private fun fetch(page: Int, reset: Boolean) {
        _state.update {
            if (reset) CharactersState(isLoading = true)
            else it.copy(isLoadingMore = true, error = null)
        }
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getCharacters(page)
                _state.update {
                    it.copy(
                        characters = it.characters + response.results, // agrega la nueva página
                        total = response.info.count,
                        nextPage = if (response.info.next != null) page + 1 else null,
                        isLoading = false,
                        isLoadingMore = false
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        isLoadingMore = false,
                        error = e.message ?: "Error desconocido"
                    )
                }
            }
        }
    }
}