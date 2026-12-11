package com.example.atlantik

import androidx.compose.material3.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.atlantik.ecrans.EcranAccueil
import com.example.atlantik.ecrans.ListeReservation
import com.example.atlantik.navigation.Destination
import com.example.atlantik.ui.theme.AtlantikTheme
import com.example.atlantik.viewModel.ReservationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtlantikTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val reservationViewModel: ReservationViewModel = viewModel()
                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ) {
                        composable(Destination.Accueil.route) { // Début bloc route : Écran d'accueil
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Liste.route) },
                                versAjout = { navController.navigate(Destination.Ajout.route) }
                            )
                        }
                        composable(Destination.Liste.route) {
                            ListeReservation(
                                viewModel = reservationViewModel,
                                retourAccueil = { navController.popBackStack() }
                            )
                        }
                    }
                }

            }
        }
    }
}