package com.example.mp3_redsocial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mp3_redsocial.ui.FormularioScreen
import com.example.mp3_redsocial.ui.ListaScreen
import com.example.mp3_redsocial.ui.PublicacionViewModel
import com.example.mp3_redsocial.ui.theme.Mp3_redsocialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mp3_redsocialTheme {
                App()
            }
        }
    }
}

@Composable
fun App(vm: PublicacionViewModel = viewModel()) {
    val publicaciones by vm.publicaciones.collectAsState()
    var enFormulario by rememberSaveable { mutableStateOf(false) }

    if (enFormulario) {
        BackHandler { enFormulario = false }
        FormularioScreen(
            onGuardar = { titulo, descripcion, fotoUri, fecha ->
                vm.guardar(titulo, descripcion, fotoUri, fecha)
                enFormulario = false
            },
            onCancelar = { enFormulario = false }
        )
    } else {
        ListaScreen(
            publicaciones = publicaciones,
            onNueva = { enFormulario = true },
            onEliminar = { vm.eliminar(it) }
        )
    }
}