package com.cielo.notasapp

import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.*

fun formatearFechaHora(timestamp: Timestamp?): String {
    if (timestamp == null) return ""
    val date = timestamp.toDate()
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    return sdf.format(date)
}
