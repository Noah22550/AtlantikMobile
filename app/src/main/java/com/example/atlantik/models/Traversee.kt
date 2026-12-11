package com.example.atlantik.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Traversee(
    @SerialName("NOTRAVERSEE")
    val noTraversee: Int,
    @SerialName("NOLIAISON")
    val noLiaison: Int,
    @SerialName("NOBATEAU")
    val noBateau: Int,
    @SerialName("DATEHEUREDEPART")
    val dateHeureDepart: String,
    @SerialName("DATEHEUREARRIVEE")
    val dateHeureArrivee: String,
    @SerialName("CLOTUREEMBARQUEMENT")
    val clotureEmbarquement: Int
) {
    val estCloture: Boolean
        get() = clotureEmbarquement == 1
}