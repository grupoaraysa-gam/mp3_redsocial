package com.example.mp3_redsocial.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

object FotoUtils {

    fun crearArchivoFoto(context: Context): File {
        val carpeta = File(context.filesDir, "fotos").apply { mkdirs() }
        return File(carpeta, "foto_${System.currentTimeMillis()}.jpg")
    }

    fun uriParaCamara(context: Context, archivo: File): Uri =
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", archivo)

    fun copiarDeGaleria(context: Context, origen: Uri): String? {
        val destino = crearArchivoFoto(context)
        val entrada = context.contentResolver.openInputStream(origen) ?: return null
        entrada.use { input ->
            destino.outputStream().use { output -> input.copyTo(output) }
        }
        return Uri.fromFile(destino).toString()
    }
}