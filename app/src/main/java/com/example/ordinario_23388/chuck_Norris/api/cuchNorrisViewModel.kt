package com.example.ordinario_23388.chuck_Norris.api

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class cuchNorrisViewModel:ViewModel()  {
    var chisteActual by mutableStateOf<Contenido?>(null)
        private set

    fun fetchChistes() {
        viewModelScope.launch {
            val resultado = withContext(Dispatchers.IO) {
                MetodosApi().obtenerChiste()
            }
            chisteActual = resultado
        }
    }
}
