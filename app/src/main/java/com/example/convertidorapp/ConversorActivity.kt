package com.example.convertidorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ConversorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ConversorDeTemperatura()
                }
            }
        }
    }
}

@Composable
fun ConversorDeTemperatura() {
    var celsiusText by remember { mutableStateOf(TextFieldValue("")) }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            " °Conversor de Temperatura° ",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        TextField(
            value = celsiusText,
            onValueChange = { celsiusText = it },
            label = { Text("Grados Celsius") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF0F0F0),
                unfocusedContainerColor = Color(0xFFF0F0F0),
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                unfocusedIndicatorColor = Color.LightGray
        )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val celsius = celsiusText.text.toFloatOrNull()
                resultado = if (celsius != null) {
                    val fahrenheit = (celsius * 9 / 5) + 32
                    "Se convirtió a Fahrenheit: %.2f°F".format(fahrenheit)
                } else {
                    "❌ Por favor, ingresa un número válido."
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Convertir", color = Color.White)
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            resultado,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = if (resultado.startsWith("❌")) Color.Red else MaterialTheme.colorScheme.secondary
        )
    }
}
