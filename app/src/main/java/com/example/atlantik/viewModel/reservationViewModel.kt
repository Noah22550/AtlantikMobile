package com.example.atlantik.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atlantik.models.Reservation
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.utils.EmptyContent.contentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.internal.notifyAll

class ReservationViewModel : ViewModel() {


    // client HTTP initialisé lors de sa première utilisation (lazy : évite blocage au lancement App)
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
    val reservations: StateFlow<List<Reservation>> = _reservations.asStateFlow()
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    init {
        chargerReservation()
    }

    fun chargerReservation() {
        viewModelScope.launch {
            _isLoading.value = true // chargement en cours = vrai
            try {
                val resultat: List<Reservation> = httpClient.get("http://10.0.2.2:8080/reservation").body()
                _reservations.value = resultat
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
    override fun onCleared() {
        super.onCleared()
        httpClient.close()
    }
}


