package com.example.peliculasapp.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.peliculasapp.modelos.Repositorio
import com.example.peliculasapp.modelos.Usuario
import androidx.compose.runtime.State
class UsuarioViewModel (val repo: Repositorio): ViewModel(){

    private val _usuarios = mutableStateOf<List<Usuario>>(emptyList())
    val usuarios : State<List<Usuario>> = _usuarios

    init {
        getUsuarios()
    }

    private fun getUsuarios(){
        _usuarios.value = repo.getUsuarios()
    }

}