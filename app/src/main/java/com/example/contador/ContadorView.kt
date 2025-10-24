package com.example.contador

import android.R
import androidx.collection.mutableIntSetOf
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
//Aca podemos encontrar cosas como column, row, bix, spacer, padding, size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Es necesario/obligatorio para todas las funciones que tengan ui, lo que permite tambien poder
//sar elementos como text, button ,etc.
@Composable
fun contador_view(){
    var counter by remember {
        mutableIntStateOf(0)
    }
    var total_clics  by remember {
        mutableIntStateOf(0)
    }
    val counter_color = when {
        counter > 0 -> Color(0xF56420B7)
        counter < 0 -> Color(0xF5601132)
        else -> Color.Gray
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Contador simple",
            fontSize = 28.sp,

        )
        Spacer(modifier = Modifier.height(32.dp))
        Card(
        ) {
            Column (
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = "Valor actual",
                    fontSize = 28.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = counter.toString(),
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Bold,
                    color = counter_color
                )
            }

        }
        Row (
        horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){ // boton izquierda
            Button(
              onClick = {
                  counter--
                  total_clics++
              },
                modifier = Modifier.width(100.dp),

            ) {
                Text("-1", fontSize = 20.sp)
            }
            // botn +1
            Button(
                onClick = {
                    counter++
                    total_clics++
                },
                modifier = Modifier.width(100.dp)
            ) {
                Text("+1", fontSize = 20.sp)
            }
            //reset button
            OutlinedButton(
                onClick = {
                    counter = 0
                    total_clics++

                },
                modifier = Modifier.width(200.dp)
            ) {
                Text("REINICIAR")
            }
            Text(
                text = "Total de clicks : $total_clics",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}