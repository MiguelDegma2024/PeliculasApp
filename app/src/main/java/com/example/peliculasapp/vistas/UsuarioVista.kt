package com.example.peliculasapp.vistas

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.Image

import com.example.peliculasapp.modelos.Usuario
import com.example.peliculasapp.viewmodels.UsuarioViewModel

@Composable
fun UsuarioScreen(viewModel: UsuarioViewModel) {

    val usuarios = viewModel.usuarios.value
    val context = LocalContext.current

    var usuarioEditar by remember { mutableStateOf<Usuario?>(null) }
    var mostrarDialogo by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(usuarios) { usuario ->
                UsuarioCard(usuario, onLongClick = { usuarioEditar = usuario })
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        if (mostrarDialogo) {
            AgregarUsuarioDialog(
                onDismiss = { mostrarDialogo = false },
                onConfirm = { nombre, correo, edad, fotoUri ->
                    viewModel.addUsuario(nombre, correo, edad, fotoUri)
                    mostrarDialogo = false
                }
            )
        }

        usuarioEditar?.let { usuario ->
            EditarUsuarioDialog(
                usuario = usuario,
                onDismiss = { usuarioEditar = null },
                onConfirm = { id, nombre, correo, edad, fotoUri ->
                    viewModel.editarUsuario(id, nombre, correo, edad, fotoUri)
                    usuarioEditar = null
                }
            )
        }

        LaunchedEffect(usuarioEditar) {
            usuarioEditar?.let {
                Toast.makeText(context, "Editando: ${it.nombre}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

@Composable
fun UsuarioCard(usuario: Usuario, onLongClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onClick = {}, onLongClick = onLongClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ✅ Usando painterResource directamente sin Image problemático
            if (usuario.fotoUri != null) {
                AsyncImage(
                    model = usuario.fotoUri,
                    contentDescription = usuario.nombre,
                    modifier = Modifier.size(48.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                AsyncImage(
                    // ✅ Usamos AsyncImage también para recursos locales,
                    // evitando el import problemático de Image
                    model = usuario.foto,
                    contentDescription = usuario.nombre,
                    modifier = Modifier.size(48.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = usuario.nombre, style = MaterialTheme.typography.titleMedium)
                Text(text = usuario.correo, style = MaterialTheme.typography.bodySmall)
                Text(text = "Edad: ${usuario.edad}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun FotoSelector(foto: Uri?, onSeleccionar: () -> Unit) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(CircleShape)
            .background(Color.LightGray)
            .clickable { onSeleccionar() },
        contentAlignment = Alignment.Center
    ) {
        if (foto != null) {
            AsyncImage(
                model = foto,
                contentDescription = "Foto seleccionada",
                modifier = Modifier.fillMaxSize().clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Elegir foto",
                modifier = Modifier.size(48.dp)
            )
        }
    }
}

@Composable
fun AgregarUsuarioDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, Int, String?) -> Unit
) {
    var foto by remember { mutableStateOf<Uri?>(null) }
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri -> foto = uri }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nuevo Usuario") },
        text = {
            Column {
                FotoSelector(foto = foto, onSeleccionar = { launcher.launch("image/*") })
                Spacer(modifier = Modifier.height(4.dp))
                Text("Toca para elegir foto", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = edad, onValueChange = { edad = it }, label = { Text("Edad") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val edadInt = edad.toIntOrNull() ?: 0
                if (nombre.isNotBlank() && correo.isNotBlank() && edadInt > 0) {
                    onConfirm(nombre, correo, edadInt, foto?.toString())
                }
            }) { Text("Agregar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@Composable
fun EditarUsuarioDialog(
    usuario: Usuario,
    onDismiss: () -> Unit,
    onConfirm: (Int, String, String, Int, String?) -> Unit
) {
    var foto by remember { mutableStateOf<Uri?>(usuario.fotoUri?.let { Uri.parse(it) }) }
    var nombre by remember { mutableStateOf(usuario.nombre) }
    var correo by remember { mutableStateOf(usuario.correo) }
    var edad by remember { mutableStateOf(usuario.edad.toString()) }  // ✅ String

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri -> foto = uri }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Usuario") },
        text = {
            Column {
                FotoSelector(foto = foto, onSeleccionar = { launcher.launch("image/*") })
                Spacer(modifier = Modifier.height(4.dp))
                Text("Toca para elegir foto", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, singleLine = true)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = edad, onValueChange = { edad = it }, label = { Text("Edad") }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val edadInt = edad.toIntOrNull() ?: 0
                if (nombre.isNotBlank() && correo.isNotBlank() && edadInt > 0) {
                    onConfirm(usuario.id, nombre, correo, edadInt, foto?.toString())
                }
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}