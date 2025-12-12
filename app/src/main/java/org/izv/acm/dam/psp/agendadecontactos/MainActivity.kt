package org.izv.acm.dam.psp.agendadecontactos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import org.izv.acm.dam.psp.agendadecontactos.ui.compose.MainScreen
import org.izv.acm.dam.psp.agendadecontactos.ui.theme.AgendaDeContactosTheme
import org.izv.acm.dam.psp.agendadecontactos.ui.viewmodel.ContactFileViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ContactFileViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgendaDeContactosTheme {
                MainScreen(viewModel)
            }
        }
    }
}