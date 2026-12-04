package com.example.mp3_redsocial.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mp3_redsocial.data.AppDatabase
import com.example.mp3_redsocial.data.Publicacion
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PublicacionViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.obtener(application).publicacionDao()

    val publicaciones: StateFlow<List<Publicacion>> = dao.obtenerTodas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun guardar(titulo: String, descripcion: String, fotoUri: String?, fecha: Long) {
        viewModelScope.launch {
            dao.insertar(
                Publicacion(
                    titulo = titulo,
                    descripcion = descripcion,
                    fotoUri = fotoUri,
                    fecha = fecha
                )
            )
        }
    }

    fun eliminar(publicacion: Publicacion) {
        viewModelScope.launch { dao.eliminar(publicacion) }
    }
}