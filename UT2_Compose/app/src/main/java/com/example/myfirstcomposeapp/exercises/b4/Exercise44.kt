package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstcomposeapp.R

@Composable
fun Exercise44(modifier: Modifier = Modifier){
    Row(){
        Column(){
            Image(
                painter = painterResource(id = R.drawable.logo_compose_2),
                contentDescription = "logo1",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(120.dp)
            )
            Text("Scale = Crop")
        }
        Column(){
            Image(
                painter = painterResource(id = R.drawable.logo_compose_2),
                contentDescription = "logo1",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(120.dp)
            )
            Text("Scale = Fit")
        }
        Column(){
            Image(
                painter = painterResource(id = R.drawable.logo_compose_2),
                contentDescription = "logo1",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.size(120.dp)
            )
            Text("Scale = FillBounds")
        }

    }
}
@Composable
@Preview(showBackground = true)
fun MyPreviewExercise44(){
    Exercise44()
}