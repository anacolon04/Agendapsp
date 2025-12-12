package org.izv.acm.dam.psp.agendadecontactos.model.repository

import android.content.Context
import org.izv.acm.dam.psp.agendadecontactos.model.data.Contact
import java.io.File

class ContactFileRepository(private val context: Context) {

    private val fileName = "agenda.csv"

    private fun getFile(): File {
        return File(context.filesDir, fileName)
    }

    fun getContacts(): List<Contact> {
        val file = getFile()
        if (!file.exists()) return emptyList()

        return file.readLines().mapNotNull { linea ->
            // El formato CSV es: nombre,telefono
            val partes = linea.split(",")
            if (partes.size >= 2) {
                Contact(partes[0], partes[1])
            } else {
                null
            }
        }
    }

    fun addContact(contacto: Contact) {
        val file = getFile()
        // appendText añade al final sin borrar lo anterior
        file.appendText("${contacto.name},${contacto.phone}\n")
    }

    fun editContact(contactoOriginal: Contact, contactoNuevo: Contact) {
        val listaActual = getContacts().toMutableList()
        val index = listaActual.indexOf(contactoOriginal)

        if (index != -1) {
            listaActual[index] = contactoNuevo
            saveContacts(listaActual)
        }
    }

    fun deleteContact(contacto: Contact) {
        val listaActual = getContacts().toMutableList()
        listaActual.remove(contacto)
        saveContacts(listaActual)
    }

    fun saveContacts(lista: List<Contact>) {
        val file = getFile()
        // joinToString une todos los contactos separados por salto de línea
        val contenido = lista.joinToString("\n") { "${it.name},${it.phone}" }
        file.writeText(contenido + "\n")
    }
}