package com.sio22.projet_atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Client(
    @SerialName("noclient") val noclient: Int,
    @SerialName("prenom") val prenom: Int,
    @SerialName("nom") val nom: String,
    @SerialName("adresse") val adresse: String,
    @SerialName("codepostal") val codepostal: String,
    @SerialName("ville") val ville: String,
)