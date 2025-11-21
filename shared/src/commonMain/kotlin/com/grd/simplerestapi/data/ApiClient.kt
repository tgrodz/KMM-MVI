package com.grd.simplerestapi.data

import com.grd.simplerestapi.data.model.Post
import com.grd.simplerestapi.data.model.User
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import io.ktor.util.logging.KtorSimpleLogger
import kotlinx.serialization.json.Json

object ApiClient {
    private val json = Json { ignoreUnknownKeys = true }
    private val clientLogger = KtorSimpleLogger("ApiClient")
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(json)
        }
        install(Logging) {
            level = LogLevel.INFO
            logger = object : io.ktor.client.plugins.logging.Logger {
                override fun log(message: String) {
                    clientLogger.info(message)
                }
            }
        }
    }

    suspend fun fetchPosts(): List<Post> =
        client.get("https://jsonplaceholder.typicode.com/posts").body()

    suspend fun fetchUsers(): List<User> =
        client.get("https://jsonplaceholder.typicode.com/users").body()
}
