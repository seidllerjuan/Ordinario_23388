package com.example.ordinario_23388.chuck_Norris.api

import retrofit2.Response
import retrofit2.http.GET

interface InterfaceApi {
    @GET("jokes/random")
    suspend fun obtenerChiste(): Response<Contenido>

}
