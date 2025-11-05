package com.example.fuelcalculator


import androidx.versionedparcelable.VersionedParcelize
import java.io.Serializable

/*
data class Viagem(
    val distancia: Double,
    val combustivel: Double,
    val consumo: Int,

):Serializable
*/

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Viagem(
    val distancia: Double,
    val combustivel: Double,
    val consumo: Int
) : Parcelable