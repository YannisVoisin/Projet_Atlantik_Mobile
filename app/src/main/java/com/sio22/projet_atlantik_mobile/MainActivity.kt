package com.sio22.projet_atlantik_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sio22.projet_atlantik_mobile.ui.theme.Projet_Atlantik_MobileTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.sio22.projet_atlantik_mobile.ecrans.EcranAccueil
import com.sio22.projet_atlantik_mobile.ecrans.EcranReservations
import com.sio22.projet_atlantik_mobile.navigation.Destination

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

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ){
                        composable(Destination.Accueil.route) { // Début bloc route : Écran d'accueil
                            EcranAccueil(
                                versReservations = { navController.navigate(Destination.reservations.route) },
                            )
                        }
                        composable(Destination.reservations.route) { // Début bloc route : Écran d'accueil
                            EcranReservations(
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