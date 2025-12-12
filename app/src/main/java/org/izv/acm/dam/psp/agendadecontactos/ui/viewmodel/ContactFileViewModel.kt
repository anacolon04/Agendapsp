package org.izv.acm.dam.psp.agendadecontactos.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.izv.acm.dam.psp.agendadecontactos.model.data.Contact
import org.izv.acm.dam.psp.agendadecontactos.model.repository.ContactFileRepository

class ContactFileViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ContactFileRepository(application)

    private val _uiState = MutableStateFlow<List<Contact>>(emptyList())

    val uiState: StateFlow<List<Contact>> = _uiState.asStateFlow()

    var selectedContact: Contact? = null

    init {
        cargarContactos()
    }

    fun cargarContactos() {
        _uiState.value = repository.getContacts()
    }

    fun addContactVM(nombre: String, telefono: String) {
        val nuevoContacto = Contact(nombre, telefono)
        repository.addContact(nuevoContacto)
        cargarContactos() // Recargamos la lista para que la UI vea el cambio
    }

    fun editContactVM(contactoNuevo: Contact) {
        // contactoSeleccionado es el "viejo", contactoNuevo es el editado
        selectedContact?.let { viejo ->
            repository.editContact(viejo, contactoNuevo)
            cargarContactos()
        }
    }

    fun deleteContactVM(contacto: Contact) {
        repository.deleteContact(contacto)
        cargarContactos()
    }
}