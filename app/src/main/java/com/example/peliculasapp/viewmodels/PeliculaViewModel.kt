package com.example.peliculasapp.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.peliculasapp.modelos.Pelicula
import com.example.peliculasapp.modelos.PeliculaRepositorio

class PeliculaViewModel(private val repo: PeliculaRepositorio) : ViewModel() {

    private val _peliculas = mutableStateOf<List<Pelicula>>(emptyList())
    val peliculas: State<List<Pelicula>> = _peliculas

    init {
        cargarPeliculas()
    }

    private fun cargarPeliculas() {
        _peliculas.value = repo.getPeliculas()
    }
}