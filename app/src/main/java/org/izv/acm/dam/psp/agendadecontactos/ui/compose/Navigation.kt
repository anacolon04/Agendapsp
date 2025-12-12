package org.izv.acm.dam.psp.agendadecontactos.ui.compose

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.izv.acm.dam.psp.agendadecontactos.ui.viewmodel.ContactFileViewModel


@Composable
fun MainScreen(viewModel: ContactFileViewModel) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Navigation(innerPadding, viewModel)
    }
}

@Composable
fun Navigation(innerPadding : PaddingValues, viewModel: ContactFileViewModel) {

    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home-screen"
    ) {
        composable("home-screen") {
            HomeScreen(navController, innerPadding, viewModel)
        }
        composable("add-contact") {
            AddContact(navController, innerPadding, viewModel)
        }
        composable("edit-contact") {
            EditContact(navController, innerPadding, viewModel)
        }
    }
}