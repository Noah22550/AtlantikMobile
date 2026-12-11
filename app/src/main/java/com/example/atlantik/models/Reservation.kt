package com.example.atlantik.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Reservation(
    @SerialName("NORESERVATION")
    val noReservation: Int,
    @SerialName("DATEHEURE")
    val dateHeure: String,
    @SerialName("MONTANTTOTAL")
    val montantTotal: Double,
    @SerialName("PAYE")
    val paye: Int,
    @SerialName("DATEHEUREDEPART")
    val dateHeureDepart: String,
    @SerialName("portdepart")
    val portDepart: String,
    @SerialName("portarrivee")
    val portArrivee: String
) {
    val estPaye: Boolean
        get() = paye == 1
}