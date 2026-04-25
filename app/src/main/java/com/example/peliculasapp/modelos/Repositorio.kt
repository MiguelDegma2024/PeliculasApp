package com.example.peliculasapp.modelos

import com.example.peliculasapp.R

class Repositorio {

    private val usuarios = mutableListOf(
        Usuario(1,"Mario","mparra@tec.mx",30, R.drawable.usuario),
        Usuario(2,"Miguel","A01255388@tec.mx",20, R.drawable.usuario),
        Usuario(3,"Jorge","Jorge@tec.mx",21,R.drawable.usuario),
        Usuario(4,"Ruben","Ruben@tec.mx",21,R.drawable.usuario)
    )

    fun getUsuarios(): List<Usuario> {
        return usuarios
    }

    fun addUsuario(usuario: Usuario) {
        usuarios.add(usuario)
    }

    fun editarUsuario(usuario: Usuario) {
        val indice = usuarios.indexOfFirst { it.id == usuario.id }

        if (indice != -1) {
            usuarios[indice] = usuario
        }
    }
}