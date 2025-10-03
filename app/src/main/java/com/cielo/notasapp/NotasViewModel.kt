package com.cielo.notasapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore

class NotasViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val _notas = mutableStateListOf<Nota>()
    val notas: List<Nota> get() = _notas

    init {
        obtenerNotas()
    }

    private fun obtenerNotas() {
        db.collection("notas").addSnapshotListener { snapshots, _ ->
            _notas.clear()
            for (doc in snapshots!!) {
                val nota = doc.toObject(Nota::class.java)
                nota.id = doc.id
                _notas.add(nota)
            }
        }
    }

    fun agregarNota(titulo: String, contenido: String) {
        val nota = Nota(
            titulo = titulo,
            contenido = contenido,
            fechaEdicion = Timestamp.now()
        )
        db.collection("notas").add(nota)
    }

    fun editarNota(id: String, titulo: String, contenido: String) {
        val nota = Nota(
            titulo = titulo,
            contenido = contenido,
            fechaEdicion = Timestamp.now()
        )
        db.collection("notas").document(id).set(nota)
    }

    fun eliminarNota(id: String) {
        db.collection("notas").document(id).delete()
    }
}
