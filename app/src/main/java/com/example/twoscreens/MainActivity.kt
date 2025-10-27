package com.example.twoscreens

import android.os.Bundle
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Column
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.twoscreens.data.Persona
import com.example.twoscreens.ui.PersonaItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                ListaPersonas()
            }
        }
    }
}

@Composable
fun ListaPersonas() {
    val personas = remember { mutableStateListOf<Persona>() }
    val context = LocalContext.current

    // Inicializa con 2 personas predefinidas
    LaunchedEffect(Unit) {
        if (personas.isEmpty()) {
            personas.addAll(
                listOf(
                    Persona(
                        cui = "20250001",
                        nombre = "Luis",
                        apellido = "Yana",
                        avatarResId = getAvatarResource(context, 1)
                    ),
                    Persona(
                        cui = "20250002",
                        nombre = "Yasmin",
                        apellido = "Chani",
                        avatarResId = getAvatarResource(context, 2)
                    )
                )
            )

            // luego genera automáticamente las demás (del 3 al 20)
            for (index in 2 until 20) {
                personas.add(
                    Persona(
                        cui = "202500${index + 1}",
                        nombre = "Nombre ${index + 1}",
                        apellido = "Apellido ${index + 1}",
                        avatarResId = getAvatarResource(context, index + 1)
                    )
                )
            }
        }
    }

    Column()
    {
        Button(
            onClick = {
                val nuevoIndex = personas.size + 1
                personas.add(
                    Persona(
                        cui = "202500${nuevoIndex}",
                        nombre = "Nombre ${nuevoIndex}",
                        apellido = "Apellido ${nuevoIndex}",
                        avatarResId = getAvatarResource(context, nuevoIndex)
                    )
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text("Agregar persona")
        }

        LazyColumn {
            items(personas) { persona ->
                PersonaItem(persona)
            }
        }
    }
}


fun getAvatarResource(context: android.content.Context, index: Int): Int {
    val resourceName = "avatar$index"
    val resId = context.resources.getIdentifier(resourceName, "drawable", context.packageName)
    return if (resId != 0) resId else R.drawable.default_avatar
}
