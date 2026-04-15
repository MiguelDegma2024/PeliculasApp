package com.example.peliculasapp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.peliculasapp.modelos.Repositorio

class UsuarioViewModelFactory(private val repo: Repositorio) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UsuarioViewModel::class.java)) {  // ← corregido
            return UsuarioViewModel(repo) as T   // ← corregido
        }
        throw IllegalArgumentException("Desconocido")
    }
}