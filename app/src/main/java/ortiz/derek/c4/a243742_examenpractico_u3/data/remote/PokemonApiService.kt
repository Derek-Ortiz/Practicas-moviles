package ortiz.derek.c4.a243742_examenpractico_u3.data.remote

import ortiz.derek.c4.a243742_examenpractico_u3.models.PokemonDetails
import ortiz.derek.c4.a243742_examenpractico_u3.models.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {

    @GET("pokemon")
    suspend fun getPokemons(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): PokemonResponse

    @GET("pokemon/{name}")
    suspend fun getPokemonDetails(@Path("name") name: String): PokemonDetails
}