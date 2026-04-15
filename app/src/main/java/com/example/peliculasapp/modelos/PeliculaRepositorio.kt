package com.example.peliculasapp.modelos

class PeliculaRepositorio {
    fun getPeliculas(): List<Pelicula> {
        return listOf(
            Pelicula(
                id = 1,
                titulo = "Interstellar",
                categoria = "Ciencia Ficción",
                duracion = "2h 49min",
                sinopsis = "Un equipo de exploradores viaja a través de un agujero de gusano en el espacio para asegurar la supervivencia de la humanidad."
            ),
            Pelicula(
                id = 2,
                titulo = "El Padrino",
                categoria = "Drama / Crimen",
                duracion = "2h 55min",
                sinopsis = "El patriarca de una dinastía del crimen organizado transfiere el control de su imperio a su reticente hijo."
            ),
            Pelicula(
                id = 3,
                titulo = "Coco",
                categoria = "Animación / Familiar",
                duracion = "1h 45min",
                sinopsis = "Un joven con el sueño de convertirse en músico viaja accidentalmente a la tierra de los muertos y descubre la historia de su familia."
            ),
            Pelicula(
                id = 4,
                titulo = "El Señor de los Anillos: La Comunidad del Anillo",
                categoria = "Fantasía / Aventura",
                duracion = "3h 28min",
                sinopsis = "Un hobbit emprende un peligroso viaje junto a una comunidad de héroes para destruir el Anillo Único y salvar la Tierra Media."
            ),
            Pelicula(
                id = 5,
                titulo = "Parasite",
                categoria = "Thriller / Drama",
                duracion = "2h 12min",
                sinopsis = "La familia de un joven desempleado se infiltra en una adinerada familia de Seúl, con consecuencias inesperadas y perturbadoras."
            ),
            Pelicula(
                id = 6,
                titulo = "Spider-Man: No Way Home",
                categoria = "Acción / Superhéroes",
                duracion = "2h 28min",
                sinopsis = "Peter Parker pide al Doctor Strange que el mundo olvide que es Spider-Man, desatando accidentalmente el multiverso."
            ) ,
            Pelicula(
            id = 7,
            titulo = "Minions",
            categoria = "Ciencia Ficción",
            duracion = "2h 49min",
            sinopsis = "Un equipo de exploradores viaja a través de un agujero de gusano en el espacio para asegurar la supervivencia de la humanidad"
        )
        )
    }
}