package com.example.peliculasapp.viewmodels


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.peliculasapp.modelos.Repositorio
import com.example.peliculasapp.modelos.Usuario
import androidx.compose.runtime.State
import com.example.peliculasapp.R

class UsuarioViewModel(val repo: Repositorio) : ViewModel() {

    private val _usuarios = mutableStateOf<List<Usuario>>(emptyList())
    val usuarios: State<List<Usuario>> = _usuarios

    init {
        getUsuarios()
    }

    private fun getUsuarios() {
        _usuarios.value = repo.getUsuarios()
    }

    fun addUsuario(nombre: String, correo: String, edad: Int, fotoUri: String?) {
        val nuevoId = (_usuarios.value.maxOfOrNull { it.id } ?: 0) + 1
        val usu = Usuario(nuevoId, nombre, correo, edad, R.drawable.usuario, fotoUri)
        repo.addUsuario(usu)
        _usuarios.value = repo.getUsuarios()
    }

    fun editarUsuario(Id: Int, nombre: String, correo: String, edad: Int, fotoUri: String?) {

        val usu = Usuario(Id, nombre, correo, edad, R.drawable.usuario, fotoUri)
        repo.editarUsuario(usu)
        _usuarios.value = repo.getUsuarios()
    }


}