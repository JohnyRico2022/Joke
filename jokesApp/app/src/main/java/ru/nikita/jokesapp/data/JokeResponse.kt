package ru.nikita.jokesapp.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class JokeResponse(
    @Json(name = "text") val text: String,
    @Json(name = "jokeId") val jokeId: Long?,
    @Json(name = "category") val category: String,
    @Json(name = "allShown") val allShown: Boolean,
    @Json(name = "remaining") val remaining: Int,
    @Json(name = "totalJokes") val totalJokes: Int?
)

data class ResetResponse(
    @Json(name = "status") val status: String
)