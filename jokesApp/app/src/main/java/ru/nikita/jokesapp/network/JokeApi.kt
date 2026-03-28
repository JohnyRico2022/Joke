package ru.nikita.jokesapp.network

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import ru.nikita.jokesapp.data.JokeResponse
import ru.nikita.jokesapp.data.ResetResponse

interface JokeApi {

    @GET("api/v1/joke/norris")
    suspend fun getNorrisJoke(@Query("userId") userId: String): JokeResponse

    @GET("api/v1/joke/statham")
    suspend fun getStathamJoke(@Query("userId") userId: String): JokeResponse

    @GET("api/v1/joke/it")
    suspend fun getItJoke(@Query("userId") userId: String): JokeResponse

    @GET("api/v1/joke/random")
    suspend fun getRandomJoke(@Query("userId") userId: String): JokeResponse

    @POST("api/v1/joke/reset")
    suspend fun resetProgress(@Query("userId") userId: String): ResetResponse
}