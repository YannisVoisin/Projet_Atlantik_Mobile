package com.sio22.projet_atlantik_mobile.ecrans

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranAccueil(versReservations: () -> Unit, versConnexion: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Bienvenue sur Atlantik", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = versConnexion, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Se connecter")
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = versReservations, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Voir la liste de mes Traversées")
        }

    }
}