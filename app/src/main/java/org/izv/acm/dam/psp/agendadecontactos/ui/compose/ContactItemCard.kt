package org.izv.acm.dam.psp.agendadecontactos.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import org.izv.acm.dam.psp.agendadecontactos.model.data.Contact
import org.izv.acm.dam.psp.agendadecontactos.ui.viewmodel.ContactFileViewModel


@Composable
fun ContactItemCard(contacto: Contact,
                    navController: NavController,
                    viewModel: ContactFileViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        onClick = {
            viewModel.selectedContact = contacto
            navController.navigate("edit-contact")}
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "${contacto.name}   ${contacto.phone}")
        }
    }
}