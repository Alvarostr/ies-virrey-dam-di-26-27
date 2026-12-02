package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt


@Composable
fun MyProgressIndicator(modifier: Modifier = Modifier){
    var progress1 by rememberSaveable{ mutableStateOf(0f) }
    var progress2 by rememberSaveable{mutableStateOf(0f) }
    Column (modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        LinearProgressIndicator(
            progress = {progress1},
            modifier = Modifier.fillMaxWidth()
        )
        Text("${(progress1 * 100).roundToInt()} %")
        Button(onClick = {progress1 = (progress1 + 0.1f).coerceAtMost(1f)},
            enabled = progress1 < 1f){
            Text("Download 10 % more")
        }
        CircularProgressIndicator(
            progress = {progress2},
        )
        Text("${(progress2 * 100).roundToInt()} %")
        Button(onClick = {progress2 = (progress2 + 0.1f).coerceAtMost(1f)},
            enabled = progress2 < 1f){
            Text("Download 10 % more")
        }
    }
}

@Composable
fun MyProgressIndicator2(modifier: Modifier = Modifier) {
    var loading by rememberSaveable { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Button(
            onClick = {loading = !loading}
        ) {
            Text(if(loading) "Stop" else "Load")
        }
        if(loading){
            CircularProgressIndicator()
            LinearProgressIndicator()
        }
    }
}
@Composable
@Preview(showBackground = true)
fun MyPreviewMyProgress(){
    MyProgressIndicator()
    //MyProgressIndicator2()
}