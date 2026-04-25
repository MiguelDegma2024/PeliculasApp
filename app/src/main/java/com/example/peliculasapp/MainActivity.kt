package com.example.peliculasapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat.enableEdgeToEdge
import com.example.peliculasapp.modelos.PeliculaRepositorio
import com.example.peliculasapp.modelos.Repositorio
import com.example.peliculasapp.viewmodels.PeliculaViewModel
import com.example.peliculasapp.viewmodels.PeliculaViewModelFactory
import com.example.peliculasapp.viewmodels.UsuarioViewModel
import com.example.peliculasapp.viewmodels.UsuarioViewModelFactory
import com.example.peliculasapp.vistas.PeliculaScreen
import com.example.peliculasapp.vistas.UsuarioScreen

class MainActivity : ComponentActivity() {
    private val TAG = "PELICULAS"

    // ViewModel de Películas
    private val peliculaViewModel: PeliculaViewModel by viewModels {
        PeliculaViewModelFactory(PeliculaRepositorio())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Log.d(TAG, "Create")
        Toast.makeText(this, "Create", Toast.LENGTH_SHORT).show()

        setContent {
            PeliculaScreen(viewModel = peliculaViewModel)
        }
    }
}

/*class MainActivity : ComponentActivity() {

    private val viewModel: UsuarioViewModel by viewModels {
        UsuarioViewModelFactory(Repositorio())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            UsuarioScreen(viewModel = viewModel)
        }
    }

    @Composable
    fun Greeting(
        name: String,
        modifier: Modifier = Modifier
    ) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "onResume", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, "onPause", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Toast.makeText(this, "onStop", Toast.LENGTH_SHORT).show()
    }

    override fun onRestart() {
        super.onRestart()
        Toast.makeText(this, "onRestart", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Toast.makeText(this, "onDestroy", Toast.LENGTH_SHORT).show()
    }
}*/