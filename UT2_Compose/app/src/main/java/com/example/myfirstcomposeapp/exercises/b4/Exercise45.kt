package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.isTraceInProgress
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun Exercise45(){
    var charge by rememberSaveable{ mutableStateOf(0f) }
    Exercise45Content(charge, onChargeChange = {charge = it})
}
@Composable
fun Exercise45Content(
    charge:Float,
    onChargeChange:(Float) ->Unit,
    modifier: Modifier = Modifier){
    val percent = charge.roundToInt()
    val color = when{
        percent >=50 -> Color(0xFF2E7D32)
        percent >=20 -> Color(0xFFEF6C00)
        else -> Color(0xFFC62828)
    }
    Column(){
            Text("Charge", fontSize = 18.sp)
            Slider(
                value = charge,
                onValueChange = onChargeChange,
                valueRange = 0f..100f,
                steps = 9
            )
            LinearProgressIndicator(
                progress = {charge/100f},
                modifier = Modifier.fillMaxWidth()
            )
        Text(text="${charge.roundToInt()} %", color = color)
        }



    }
@Composable
@Preview(showBackground = true)
fun MyPreviewExercise45(){
    Exercise45()
}