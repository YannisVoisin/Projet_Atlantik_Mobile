package com.sio22.projet_atlantik_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sio22.projet_atlantik_mobile.ui.theme.Projet_Atlantik_MobileTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.sio22.projet_atlantik_mobile.ecrans.EcranAccueil
import com.sio22.projet_atlantik_mobile.ecrans.EcranConnexion
import com.sio22.projet_atlantik_mobile.ecrans.EcranReservations
import com.sio22.projet_atlantik_mobile.navigation.Destination
import com.sio22.projet_atlantik_mobile.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    val navController = rememberNavController()
                    val authViewModel: AuthViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ){
                        composable(Destination.Accueil.route) { // Début bloc route : Écran d'accueil
                            EcranAccueil(
                                versReservations = { navController.navigate(Destination.reservations.route) },
                                versConnexion = { navController.navigate(Destination.Connexion.route) },
                            )
                        }
                        composable(Destination.reservations.route) { // Début bloc route : Écran d'accueil
                            EcranReservations(
                            )
                        }
                        composable(Destination.Connexion.route){
                            EcranConnexion(
                                messageErreur = authViewModel.messageErreur,
                                onValider = { identifiant, motDePasse ->
                                    authViewModel.authentifier(identifiant, motDePasse)
                                    // Si la connexion réussit, on navigue vers l'accueil et
                                    // on nettoie l'historique du login
                                    if (authViewModel.estConnecte) {
                                        navController.navigate(Destination.Accueil.route) {
                                            popUpTo(Destination.Connexion.route) { inclusive = true }
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Projet_Atlantik_MobileTheme {
        Greeting("Android")
    }
}