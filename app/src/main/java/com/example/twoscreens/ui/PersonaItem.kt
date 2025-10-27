package com.example.twoscreens.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.twoscreens.data.Persona

@Composable
fun PersonaItem(persona: Persona) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Image(
            painter = painterResource(id = persona.avatarResId),
            contentDescription = "Avatar",
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = "CUI: ${persona.cui}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Nombre: ${persona.nombre}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Apellido: ${persona.apellido}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
