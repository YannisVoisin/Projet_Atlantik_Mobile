package com.sio22.projet_atlantik_mobile.viewmodel

import androidx.lifecycle.viewModelScope
import com.sio22.projet_atlantik_mobile.modele.Reservation
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import androidx.lifecycle.ViewModel

class ReservationsViewModel : ViewModel()  {

    private val httpClient by lazy {
        HttpClient(CIO) { // création client Ktor Coroutine-based I/O
            install(ContentNegotiation) { // plugin pour gérer la sérialisation
                json(Json { // Active le module de sérialisation JSON pour Ktor
                    ignoreUnknownKeys = true // Ignore les champs inattendus reçus de l'API
                    isLenient = true // … pour tolérer un JSON légèrement mal formé
                })
            }
        }
    }
    private val _reservations = MutableStateFlow<List<Reservation>>(emptyList())

    val produits: StateFlow<List<Reservation>> = _reservations.asStateFlow()

    private val _isLoading = MutableStateFlow(true)

    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init { // Bloc exécuté à la création du ViewModel (cf. Kotlin, constructeurs)
        chargerReservations()
    }

    fun chargerReservations() { // nota bene : fonction public (accessible depuis la vue)
        viewModelScope.launch {

            // Lance une coroutine liée au cycle de vie du ViewModel

            // (annulée automatiquement s'il est détruit)
            _isLoading.value = true // chargement en cours = vrai
            try {
                // Appel HTTP GET vers API et convertit JSON reçu en liste d'objets Produit
                val resultat: List<Reservation> = httpClient.get("http://10.0.2.2:8080/reservations").body()

                _reservations.value = resultat // MAJ liste des produits -> notifiera la Vue ! ! !
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false  // Désactive l'indicateur de chargement dans tous les cas
            }
        }
    }
}