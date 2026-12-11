
package com.example.taller2_bim2

import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

// Datos de cada ventana: título, layout XML que muestra y color de su botón
data class Ejercicio(
    val titulo: String,
    val layout: Int,
    val color: Color
)

val ejercicios = listOf(
    Ejercicio("Ejercicio 1 · LinearLayout", R.layout.ejercicio1, Color(0xFF2196F3)),
    Ejercicio("Ejercicio 2 · RelativeLayout", R.layout.ejercicio2, Color(0xFFFF9800)),
    Ejercicio("Ejercicio 3 · ConstraintLayout", R.layout.ejercicio3, Color(0xFF6750A4)),
    Ejercicio("Ejercicio 4 · FrameLayout", R.layout.ejercicio4, Color(0xFF009688)),
    Ejercicio("Ejercicio 5 · GridLayout", R.layout.ejercicio5, Color(0xFFE53935)),
)

// Ventana de un ejercicio: barra con título y "Regresar", y debajo el layout XML.
// AndroidView permite mostrar vistas clásicas (XML) dentro de Compose.
@Composable
fun EJERCICIO(
    ejercicio: Ejercicio,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier
) {
    // El botón "atrás" del sistema también vuelve a la botonera
    BackHandler(onBack = onRegresar)

    Column(modifier = modifier.fillMaxSize()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = ejercicio.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = onRegresar,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6750A4)
                )
            ) {
                Text("Regresar")
            }
        }

        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            factory = { context ->
                val inflater = LayoutInflater.from(context)
                val vista: View = if (ejercicio.layout == R.layout.ejercicio3) {
                    // El ejercicio 3 ya trae su propio ScrollView
                    inflater.inflate(ejercicio.layout, null, false)
                } else {
                    // Los demás se envuelven en un ScrollView para que se puedan
                    // ver completos también con el teléfono en horizontal
                    ScrollView(context).apply {
                        isFillViewport = true
                        inflater.inflate(ejercicio.layout, this, true)
                    }
                }
                // Fondo claro fijo: el tema XML es claro y así el texto se lee
                // aunque el emulador esté en modo oscuro
                vista.setBackgroundColor(android.graphics.Color.WHITE)
                if (ejercicio.layout == R.layout.ejercicio5) {
                    configurarCalculadora(vista)
                }
                vista
            }
        )
    }
}

// Lógica sencilla para que el teclado del Ejercicio 5 funcione de verdad
// (el taller solo pide el diseño; esto es un extra).
private fun configurarCalculadora(raiz: View) {
    val pantalla = raiz.findViewById<TextView>(R.id.tvPantalla)
    val teclado = raiz.findViewById<GridLayout>(R.id.gridTeclado)

    var acumulado: Double? = null
    var operador: String? = null
    var empezarNumeroNuevo = true

    fun mostrar(valor: Double) {
        pantalla.text = if (valor % 1.0 == 0.0 && kotlin.math.abs(valor) < 1e15) {
            valor.toLong().toString()
        } else {
            valor.toString()
        }
    }

    fun operar(a: Double, b: Double, op: String): Double = when (op) {
        "+" -> a + b
        "−" -> a - b
        "×" -> a * b
        "÷" -> if (b == 0.0) Double.NaN else a / b
        else -> b
    }

    for (i in 0 until teclado.childCount) {
        val boton = teclado.getChildAt(i) as? Button ?: continue
        boton.setOnClickListener {
            val tecla = boton.text.toString()
            when {
                tecla.all { it.isDigit() } -> {
                    val actual = pantalla.text.toString()
                    pantalla.text = if (empezarNumeroNuevo || actual == "0") tecla else actual + tecla
                    empezarNumeroNuevo = false
                }

                tecla == "C" -> {
                    acumulado = null
                    operador = null
                    empezarNumeroNuevo = true
                    pantalla.text = "0"
                }

                else -> { // + − × ÷ =
                    val actual = pantalla.text.toString().toDoubleOrNull() ?: 0.0
                    val previo = acumulado
                    val op = operador
                    val resultado = if (previo != null && op != null && !empezarNumeroNuevo) {
                        operar(previo, actual, op)
                    } else {
                        actual
                    }

                    if (resultado.isNaN()) {
                        pantalla.text = "Error"
                        acumulado = null
                        operador = null
                    } else {
                        mostrar(resultado)
                        acumulado = if (tecla == "=") null else resultado
                        operador = if (tecla == "=") null else tecla
                    }
                    empezarNumeroNuevo = true
                }
            }
        }
    }
}
