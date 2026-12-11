package co.edu.unal.rickandmorty.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// Endpoints del API.
interface RickAndMortyApi {

    // GET /character?page=1
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int = 1): CharacterResponse

    // GET /character/{id}
    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): Character
}

object RetrofitClient {
    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    private val client = OkHttpClient.Builder()
        // Registra cada petición para el panel y Logcat (tag:API)
        .addInterceptor(RequestLogInterceptor())
        // Imprime headers y JSON completo en Logcat (okhttp)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    val api: RickAndMortyApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create()) // JSON a objetos Kotlin
            .build()
            .create(RickAndMortyApi::class.java)
    }
}