package ortiz.derek.c4.a243742_examenpractico_u3.views

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox
import ortiz.derek.c4.a243742_examenpractico_u3.models.PokemonDetails
import ortiz.derek.c4.a243742_examenpractico_u3.viewmodels.FavoritosViewModel

@Composable
fun FavoritosView(navController: NavController, viewModel: FavoritosViewModel = hiltViewModel()) {
    val favoritePokemons by viewModel.favoritePokemons.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var pokemonToDelete by remember { mutableStateOf<PokemonDetails?>(null) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        modifier = Modifier.fillMaxSize()
    ) { 
        items(favoritePokemons) { pokemon ->
            val deleteAction = SwipeAction(
                onSwipe = {
                    pokemonToDelete = pokemon
                    showDialog = true
                },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete"
                    )
                },
                background = androidx.compose.ui.graphics.Color.Red
            )
            SwipeableActionsBox(endActions = listOf(deleteAction)) {
                PokemonCard(
                    pokemon = pokemon,
                    isFavorite = true,
                    onCardClick = { navController.navigate("ViewDetails/${pokemon.name}") },
                    onFavoriteClick = { 
                        pokemonToDelete = pokemon
                        showDialog = true
                    }
                )
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Delete Favorite") },
            text = { Text("Are you sure you want to delete ${pokemonToDelete?.name?.replaceFirstChar { it.uppercase() }} from your favorites?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        pokemonToDelete?.let { viewModel.deleteFavorite(it) }
                        showDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
