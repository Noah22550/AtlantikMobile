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

class MainActivity : ComponentActivity() {
    data class Reservation(
        val noReservation: Int,
        val noTraversee: Int,
        val noClient: Int,
        val dateHeure: String,
        val montantTotal: Double,
        val paye: Boolean,
        val modeReglement: String? = null
    )

    val mockReservations = listOf(
        // 1. Donnée exacte du dump SQL (2 Adultes, 1 Junior, 2 Enfants, 1 Voiture < 5m)
        Reservation(
            noReservation = 1,
            noTraversee = 1,
            noClient = 1,
            dateHeure = "2021-04-28 19:20:00",
            montantTotal = 209.10,
            paye = true,
            modeReglement = null
        ),
        // 2. Traversée 1 - 1 Adulte seul (piéton)
        Reservation(
            noReservation = 2,
            noTraversee = 1,
            noClient = 2,
            dateHeure = "2021-05-02 09:15:00",
            montantTotal = 20.00,
            paye = true,
            modeReglement = "Carte bancaire"
        ),
        // 3. Traversée 2 - Couple + Voiture < 4m (2x20.00 + 95.00)
        Reservation(
            noReservation = 3,
            noTraversee = 2,
            noClient = 1,
            dateHeure = "2021-05-14 14:30:00",
            montantTotal = 135.00,
            paye = true,
            modeReglement = "Carte bancaire"
        ),
        // 4. Traversée 2 - Famille en attente de paiement (2 Adultes, 2 Juniors : 40.00 + 26.20)
        Reservation(
            noReservation = 4,
            noTraversee = 2,
            noClient = 3,
            dateHeure = "2021-05-19 18:05:00",
            montantTotal = 66.20,
            paye = false,
            modeReglement = null
        ),
        // 5. Traversée 3 - Camping-car + 2 Adultes (226.00 + 40.00)
        Reservation(
            noReservation = 5,
            noTraversee = 3,
            noClient = 4,
            dateHeure = "2021-06-01 11:45:00",
            montantTotal = 266.00,
            paye = true,
            modeReglement = "Virement"
        ),
        // 6. Traversée 3 - Réservation non payée (1 Adulte, 1 Enfant : 20.00 + 7.00)
        Reservation(
            noReservation = 6,
            noTraversee = 3,
            noClient = 2,
            dateHeure = "2021-06-08 16:20:00",
            montantTotal = 27.00,
            paye = false,
            modeReglement = null
        ),
        // 7. Traversée 4 - Fourgon professionnel + 1 Adulte (208.00 + 20.00)
        Reservation(
            noReservation = 7,
            noTraversee = 4,
            noClient = 5,
            dateHeure = "2021-06-12 08:50:00",
            montantTotal = 228.00,
            paye = true,
            modeReglement = "Chèque"
        ),
        // 8. Traversée 4 - Groupe d'amis piétons (4 Adultes : 4x20.00)
        Reservation(
            noReservation = 8,
            noTraversee = 4,
            noClient = 1,
            dateHeure = "2021-06-15 21:10:00",
            montantTotal = 80.00,
            paye = true,
            modeReglement = "Carte bancaire"
        ),
        // 9. Traversée 5 - Camion livraison + 2 Adultes (295.00 + 40.00)
        Reservation(
            noReservation = 9,
            noTraversee = 5,
            noClient = 5,
            dateHeure = "2021-06-22 10:00:00",
            montantTotal = 335.00,
            paye = false,
            modeReglement = null
        ),
        // 10. Traversée 5 - 1 Adulte, 1 Junior, 1 Voiture < 5m (20.00 + 13.10 + 142.00)
        Reservation(
            noReservation = 10,
            noTraversee = 5,
            noClient = 3,
            dateHeure = "2021-06-27 13:40:00",
            montantTotal = 175.10,
            paye = true,
            modeReglement = "Espèces"
        ),
        // 11. Traversée 6 - Dernier départ du jour (2 Adultes, 1 Enfant : 40.00 + 7.00)
        Reservation(
            noReservation = 11,
            noTraversee = 6,
            noClient = 1,
            dateHeure = "2021-07-03 17:15:00",
            montantTotal = 47.00,
            paye = true,
            modeReglement = "Carte bancaire"
        ),
        // 12. Traversée 6 - Réservation dernière minute non réglée (1 Adulte, 1 Voiture < 4m : 20.00 + 95.00)
        Reservation(
            noReservation = 12,
            noTraversee = 6,
            noClient = 4,
            dateHeure = "2021-07-09 22:30:00",
            montantTotal = 115.00,
            paye = false,
            modeReglement = null
        )
    )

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

                            ListeReservation(,// On passe le ViewModel au lieu de la liste en dur
                                surClicProduit = { produit ->
                                    navController.navigate(Destination.Detail.creerRoute(produit.reference))
                                },
                                retourAccueil = { navController.popBackStack() }
                            )
                        }
                    }
                }

            }
        }
    }
}