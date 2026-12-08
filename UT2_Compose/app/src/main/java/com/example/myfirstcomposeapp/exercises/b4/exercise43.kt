package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastRoundToInt
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder
import kotlin.math.roundToInt

@Composable
fun Exercise43(modifier: Modifier = Modifier){
    var size by rememberSaveable{ mutableStateOf(24f) }
    Exercise43Content(
        size,
        {size = it},
        {size = 20f},
        modifier = modifier)
}
@Composable
fun Exercise43Content(
    size: Float,
    onSizeChange:(Float) ->Unit,
    onReset: ()->Unit,
    modifier: Modifier = Modifier){

    Column(modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "Hello Compose", fontSize = size.sp)
        Slider(
            value = size,
            onValueChange = onSizeChange,
            valueRange = 12f..40f,
            steps = 27
        )
        Text("Size: ${size.roundToInt()} sp")
        Button(onClick = onReset){
            Text("Reset")
        }

    }
}
@Preview(showBackground = true)
@Composable
fun MyPreviewExercise43(){
//    Exercise43Content(
//        size = 30f,
//        onSizeChange = {},
//        onReset = {}
//    )
    Exercise43()
}
