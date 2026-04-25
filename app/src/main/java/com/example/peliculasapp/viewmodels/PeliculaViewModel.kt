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
        _peliculas.value = repo.getPeliculas().toList()
    }

    fun addPelicula(titulo: String, categoria: String, duracion: String, sinopsis: String, imagenUri: String?) {
        val nuevoId = (_peliculas.value.maxOfOrNull { it.id } ?: 0) + 1
        val nuevaPelicula = Pelicula(nuevoId, titulo, categoria, duracion, sinopsis, imagenUri)
        repo.addPelicula(nuevaPelicula)
        _peliculas.value = repo.getPeliculas().toList()
    }

    fun deletePelicula(id: Int) {
        repo.deletePelicula(id)
        _peliculas.value = repo.getPeliculas().toList()
    }

    fun editarPelicula(id: Int, titulo: String, categoria: String, duracion: String, sinopsis: String, imagenUri: String?) {
        repo.editarPelicula(id, titulo, categoria, duracion, sinopsis, imagenUri)
        _peliculas.value = repo.getPeliculas().toList()
    }
}