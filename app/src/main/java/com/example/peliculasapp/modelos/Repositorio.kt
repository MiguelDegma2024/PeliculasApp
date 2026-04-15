package com.example.peliculasapp.modelos

class Repositorio {
    fun getUsuarios(): List<Usuario>{
        return listOf(
            Usuario(1,"Mario","mparra@tec.mx",30),
            Usuario(2,"Miguel","A01255388@tec.mx",20),
            Usuario(3,"Jorge","Jorge@tec.mx",21),
            Usuario(4,"Ruben","Ruben@tec.mx",21)
        )
    }
}