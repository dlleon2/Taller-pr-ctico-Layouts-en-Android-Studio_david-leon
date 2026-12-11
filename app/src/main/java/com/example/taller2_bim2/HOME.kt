
package com.example.taller2_bim2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Botonera principal: un botón por cada ejercicio del taller.
// Cada botón avisa a MainActivity qué ejercicio (índice de la lista) debe abrir.
@Composable
fun HOME(
    onAbrirEjercicio: (Int) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "TALLER DE LAYOUTS",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("👤", fontSize = 28.sp)
            Text("▣", fontSize = 28.sp)
            Text("⚙️", fontSize = 28.sp)
        }

        Spacer(modifier = Modifier.height(25.dp))

        ejercicios.forEachIndexed { indice, ejercicio ->
            Button(
                onClick = { onAbrirEjercicio(indice) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ejercicio.color
                )
            ) {
                Text(ejercicio.titulo)
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
