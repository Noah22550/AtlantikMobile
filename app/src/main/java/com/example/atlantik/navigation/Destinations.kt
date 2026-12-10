package com.example.atlantik.navigation

sealed class Destination(val route: String) {
    object Accueil : Destination("accueil") // route
    object Liste : Destination("liste")
    object Detail : Destination("detail/{reference}") {
        fun creerRoute(reference: String) = "detail/$reference"
    }
    object Ajout : Destination("ajout")
}