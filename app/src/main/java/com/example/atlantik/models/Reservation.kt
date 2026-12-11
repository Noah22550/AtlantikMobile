package com.example.atlantik.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Reservation(
    @SerialName("NORESERVATION")
    val noReservation: Int,
    @SerialName("NOTRAVERSEE")
    val noTraversee: Int,
    @SerialName("NOCLIENT")
    val noClient: Int,
    @SerialName("DATEHEURE")
    val dateHeure: String,
    @SerialName("MONTANTTOTAL")
    val montantTotal: Double,
    @SerialName("PAYE")
    val paye: Int,
    @SerialName("MODEREGLEMENT")
    val modeReglement: String? = null
) {
    val estPaye: Boolean
        get() = paye == 1
}