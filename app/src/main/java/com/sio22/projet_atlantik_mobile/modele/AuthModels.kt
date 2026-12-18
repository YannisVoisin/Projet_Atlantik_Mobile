package com.sio22.projet_atlantik_mobile.modele

import kotlinx.serialization.Serializable


@Serializable
data class LoginRequest(
    val identifiant: String,
    val motdepasse: String
)

@Serializable
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null, // <-- Ajout property pour prise en charge token JWT
    val client: Client?
)