package ortiz.derek.c4.a243742_examenpractico_u3.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ortiz.derek.c4.a243742_examenpractico_u3.models.PokemonResult
import ortiz.derek.c4.a243742_examenpractico_u3.repository.PokemonRepository
import javax.inject.Inject

@HiltViewModel
class BuscadorViewModel @Inject constructor(
    private val pokemonRepository: PokemonRepository
) : ViewModel() {

    val searchTerm = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val error = mutableStateOf<String?>(null)
    private val pokemonList = mutableStateOf<List<PokemonResult>>(emptyList())
    val filteredPokemonList = mutableStateOf<List<PokemonResult>>(emptyList())

    init {
        loadPokemonList()
    }

    private fun loadPokemonList() {
        isLoading.value = true
        error.value = null
        viewModelScope.launch(Dispatchers.IO) {
            try {
                pokemonList.value = pokemonRepository.getAllPokemons()
            } catch (e: Exception) {
                error.value = "No se pudo cargar la lista de Pokémon. Verifica tu conexión."
            } finally {
                isLoading.value = false
            }
        }
    }

    fun onSearchTermChange(newTerm: String) {
        searchTerm.value = newTerm
        if (newTerm.isBlank()) {
            filteredPokemonList.value = emptyList()
        } else {
            filteredPokemonList.value = pokemonList.value.filter {
                it.name.contains(newTerm, ignoreCase = true)
            }
        }
    }
}