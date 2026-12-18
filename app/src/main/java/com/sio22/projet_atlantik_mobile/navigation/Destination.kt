package com.sio22.projet_atlantik_mobile.navigation

sealed class Destination(val route: String) {
    // Sous-classes-object déclarés dans le 'bloc' ({}) de Destination
    // => Pas d’autres objets (ou classes) de type Destination possible
    object Accueil : Destination("accueil") // route

    object reservations : Destination("reservations")

    object Liste : Destination("liste")
    object Ajout : Destination("ajout")
    object Connexion : Destination("connexion")
}