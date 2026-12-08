package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstcomposeapp.R

@Composable
fun Exercise46(modifier: Modifier = Modifier){
    var inStock1 by rememberSaveable{ mutableStateOf(true) }
    var inStock2 by rememberSaveable{ mutableStateOf(true) }
    Column(){
        ProductCard(name = "Producto 1",price = 10.5f, inStock = inStock1,) {inStock1 = it }
        ProductCard(name = "Producto 2",price = 21.0f, inStock = inStock2) { inStock2 = it}
    }

}


@Composable
fun ProductCard(
    name: String, price: Float, inStock: Boolean, onStockChange: (Boolean) -> Unit){
    Card(modifier = Modifier.fillMaxWidth()){
        Image(
                painter = painterResource(R.drawable.jetpack_compose_logo),
                contentDescription = "The Compose logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(150.dp)
            )
        Text(name)
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()){
            val message = if(inStock) "In Stock" else "Out of Stock"
            Text(message,color = if (inStock) Color.Green else Color.Red)
            Switch(
                checked = inStock,
                onCheckedChange = onStockChange
            )
        }
    }
}



@Composable
@Preview(showBackground = true)
fun MyPreviewExercise46(){
    Exercise46()
}