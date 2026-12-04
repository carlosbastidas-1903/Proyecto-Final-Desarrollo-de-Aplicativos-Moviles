package com.example.veterinariamanager.data.remote

import com.example.veterinariamanager.model.PostModel
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET(Constants.POSTS_ENDPOINT)
    suspend fun obtenerReportes(): List<PostModel>

    @POST(Constants.POSTS_ENDPOINT)
    suspend fun crearReporte(@Body nuevoReporte: PostModel): PostModel
}