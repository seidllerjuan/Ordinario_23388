package com.example.ordinario_23388.chuck_Norris.api

class MetodosApi {
    private val service = RetrofitHelper.servicio

    suspend fun obtenerChiste(): Contenido? {
        val response = service.obtenerChiste()
        return if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    }
}
