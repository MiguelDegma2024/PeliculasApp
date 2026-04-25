package com.example.peliculasapp.modelos

class PeliculaRepositorio {
    private val peliculas = mutableListOf(
        Pelicula(
            id = 1, titulo = "Interstellar",
            categoria = "Ciencia Ficción", duracion = "2h 49min",
            sinopsis = "Un equipo de exploradores viaja a través de un agujero de gusano en el espacio para asegurar la supervivencia de la humanidad.",
            imagenUri = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg"
        ),
        Pelicula(
            id = 2, titulo = "El Padrino",
            categoria = "Drama / Crimen", duracion = "2h 55min",
            sinopsis = "El patriarca de una dinastía del crimen organizado transfiere el control de su imperio a su reticente hijo.",
            imagenUri = "https://image.tmdb.org/t/p/w500/3bhkrj58Vtu7enYsLepprzy7CPLR.jpg"
        ),
        Pelicula(
            id = 3, titulo = "Coco",
            categoria = "Animación / Familiar", duracion = "1h 45min",
            sinopsis = "Un joven con el sueño de convertirse en músico viaja accidentalmente a la tierra de los muertos y descubre la historia de su familia.",
            imagenUri = "https://image.tmdb.org/t/p/w500/gGEsBPAijhVUFoiNpgZXqRVWJt2.jpg"
        ),
        Pelicula(
            id = 4, titulo = "El Señor de los Anillos",
            categoria = "Fantasía / Aventura", duracion = "3h 28min",
            sinopsis = "Un hobbit emprende un peligroso viaje junto a una comunidad de héroes para destruir el Anillo Único y salvar la Tierra Media.",
            imagenUri = "https://image.tmdb.org/t/p/w500/6oom5QYQ2yQTMJIbnvbkBL9cHo6.jpg"
        ),
        Pelicula(
            id = 5, titulo = "Parasite",
            categoria = "Thriller / Drama", duracion = "2h 12min",
            sinopsis = "La familia de un joven desempleado se infiltra en una adinerada familia de Seúl, con consecuencias inesperadas y perturbadoras.",
            imagenUri = "https://image.tmdb.org/t/p/w500/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg"
        ),
        Pelicula(
            id = 6, titulo = "Spider-Man: No Way Home",
            categoria = "Acción / Superhéroes", duracion = "2h 28min",
            sinopsis = "Peter Parker pide al Doctor Strange que el mundo olvide que es Spider-Man, desatando accidentalmente el multiverso.",
            imagenUri = "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg"
        ),
        Pelicula(
            id = 7, titulo = "Minions",
            categoria = "Animación / Comedia", duracion = "1h 31min",
            sinopsis = "Los Minions buscan a un nuevo amo despiadado para servir y encuentran a Scarlet Overkill, la primera supervillana del mundo.",
            imagenUri = "https://image.tmdb.org/t/p/w500/q0R4crx2SehcEELEHTPoNkzkAhI.jpg"
        )
    )

    fun getPeliculas(): List<Pelicula> = peliculas

    fun addPelicula(pelicula: Pelicula) {
        peliculas.add(pelicula)
    }

    fun deletePelicula(id: Int) {
        peliculas.removeIf { it.id == id }
    }

    fun editarPelicula(id: Int, titulo: String, categoria: String, duracion: String, sinopsis: String, imagenUri: String?) {
        val index = peliculas.indexOfFirst { it.id == id }
        if (index != -1) {
            peliculas[index] = peliculas[index].copy(
                titulo = titulo,
                categoria = categoria,
                duracion = duracion,
                sinopsis = sinopsis,
                imagenUri = imagenUri
            )
        }
    }
}