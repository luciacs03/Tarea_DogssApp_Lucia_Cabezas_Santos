package com.example.cursoandroidcompose.composables.features.dogs

import retrofit2.http.GET

const val BASE_URL = """https://raw.githubusercontent.com/ArisGuimera/Android-Expert/refs/heads/main/api/dog/dogs.json"""

interface DogApiService {
    @GET("dogs.json")
    suspend fun getDogs(): List<Dog>
}