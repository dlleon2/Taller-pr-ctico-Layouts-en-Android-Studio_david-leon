
package com.example.taller2_bim2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.taller2_bim2.ui.theme.Taller2_Bim2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Taller2_Bim2Theme {

                // -1 = botonera principal; 0..4 = ventana del ejercicio abierto.
                // rememberSaveable conserva la ventana al rotar el emulador
                // (necesario para la tarea de rotación del Ejercicio 3).
                var ejercicioAbierto by rememberSaveable {
                    mutableIntStateOf(-1)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    if (ejercicioAbierto >= 0) {
                        EJERCICIO(
                            ejercicio = ejercicios[ejercicioAbierto],
                            onRegresar = {
                                ejercicioAbierto = -1
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        HOME(
                            onAbrirEjercicio = { indice ->
                                ejercicioAbierto = indice
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
