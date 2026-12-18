package com.sio22.projet_atlantik_mobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sio22.projet_atlantik_mobile.modele.LoginRequest
import com.sio22.projet_atlantik_mobile.modele.LoginResponse
import com.sio22.projet_atlantik_mobile.modele.Client
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class AuthViewModel : ViewModel() {
    private val httpClient by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }

    var estConnecte by mutableStateOf(false)
        private set

    var messageErreur by mutableStateOf<String?>(null)
        private set

    var utilisateurConnecte by mutableStateOf<Client?>(null)
        private set

    // --- NOUVEAUTÉ JWT : Stockage du jeton en mémoire ---
    var tokenJwt by mutableStateOf<String?>(null)
        private set

    fun authentifier(identifiantSaisi: String, mdpSaisi: String) {
        viewModelScope.launch {
            try {
                // On cible la nouvelle route login_jwt
                val response: LoginResponse = httpClient.post("http://10.0.2.2:8080/login") {
                    contentType(ContentType.Application.Json)
                    setBody(LoginRequest(identifiantSaisi, mdpSaisi))
                }.body()

                if (response.success) {
                    estConnecte = true
                    utilisateurConnecte = response.client

                    // --- NOUVEAUTÉ JWT : On récupère et stocke le token reçu du serveur ---
                    tokenJwt = response.token

                    // On met à jour la variable partagée pour le ProduitViewModel
                    tokenPartage = response.token

                    messageErreur = null
                } else {
                    estConnecte = false
                    messageErreur = response.message
                }
            } catch (e: Exception) {
                estConnecte = false
                messageErreur = "Erreur de connexion au serveur"
            }
        }
    }
    companion object {
        var tokenPartage: String? = null
            private set
    }
}