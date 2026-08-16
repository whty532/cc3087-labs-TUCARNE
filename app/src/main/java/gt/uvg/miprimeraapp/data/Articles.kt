package gt.uvg.miprimeraapp.data

import gt.uvg.miprimeraapp.model.Article

val articles = listOf(

    Article(
        author = "Ana Robles",
        title = "Cinco recetas fáciles para cocinar entre semana",
        excerpt = "Ideas rápidas para preparar comida casera sin pasar horas en la cocina.",
        readingMinutes = 5,
        date = "12 dic",
        isAuthorFollowed = true,
        isFeatured = false
    ),

    Article(
        author = "Diego Marroquín",
        title = "Cómo preparar una pizza casera paso a paso",
        excerpt = "Aprende una receta sencilla para hacer masa y hornear una pizza deliciosa.",
        readingMinutes = 8,
        date = "9 dic",
        isAuthorFollowed = false,
        isFeatured = true
    ),

    Article(
        author = "Sofía René",
        title = "Postres fáciles para compartir en familia",
        excerpt = "Tres opciones rápidas para preparar postres con ingredientes sencillos.",
        readingMinutes = 4,
        date = "7 dic",
        isAuthorFollowed = true,
        isFeatured = true
    )

)