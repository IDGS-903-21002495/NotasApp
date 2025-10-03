package com.cielo.notasapp

import com.google.firebase.Timestamp

data class Nota(
    var id: String = "",
    var titulo: String = "",
    var contenido: String = "",
    var fechaEdicion: Timestamp? = null
)
