package ortiz.derek.c4.a243742_examenpractico_u3.models

data class PokemonResponse(
    val results: List<PokemonResult>
)

data class PokemonResult(
    val name: String,
    val url: String
)