package com.example.szamtalalos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.szamtalalos.ui.theme.SzamTalalosTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamTalalosTheme {
                Kitalalas()
            }
        }
    }
}

@Composable
fun Kitalalas() {
    var kitalalandoSzam by remember { mutableIntStateOf(
        value = Random.nextInt(1, 10)
    ) }
    var tippSzam by remember {mutableStateOf(1)}
    var elet by remember {mutableStateOf(5)}
    var uzenet by remember { mutableStateOf("") }
    var jatek by remember { mutableStateOf(false) }


    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){var number by remember { mutableStateOf("") }

        Button(
            enabled = tippSzam < 10,
            onClick = {tippSzam++},
        ) {
            Text("+")
        }
        Text("$tippSzam")
        Button(
            enabled = tippSzam > 1,
            onClick = {tippSzam--},
        ) {
            Text("-")
        }
        Button(
            enabled = !jatek,
            onClick = {
                if (elet == 0){
                    uzenet = "Vesztettél"
                    jatek = true
                }
                else if (tippSzam > kitalalandoSzam){
                    elet--
                    uzenet = "Kisebb számra gondoltam!"
                } else if (tippSzam < kitalalandoSzam){
                    elet--
                    uzenet = "Nagyobb számra gondoltam!"
                } else {
                    uzenet = "Nyertél!"
                    jatek = true
                }
            })
        {
            Text(
                text = "Tipp",
                fontSize = 20.sp
            )
        }
        Button(
            onClick = {

            }
        ) {
            Text(
                text = elet.toString(),
                fontSize = 20.sp
            )
        }
        Button(
            onClick = {

            }
        ) {
            Text(
                text = uzenet,
                fontSize = 20.sp
            )
        }

        if(jatek){
            Button(onClick = {
                uzenet = ""
                kitalalandoSzam = Random.nextInt(1, 10)
                tippSzam = 1
                elet = 5
                jatek = true
            }){
                Text("Újrakezdés")
            }
        }

    }
}

