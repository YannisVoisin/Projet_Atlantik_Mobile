package com.sio22.projet_atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Reservation(
    @SerialName("noreservation") val noreserervation: Int,
    @SerialName("noclient") val noclient: Int,
    @SerialName("dateheure") val dateheure: String,
    @SerialName("portdepart") val port_depart: String,
    @SerialName("portarrivee") val port_arrivee: String,
    @SerialName("dateheuredepart") val dateheuredepart: String,
    @SerialName("montanttotal") val montanttotal: String,
    @SerialName("paye") val paye: Boolean,
)