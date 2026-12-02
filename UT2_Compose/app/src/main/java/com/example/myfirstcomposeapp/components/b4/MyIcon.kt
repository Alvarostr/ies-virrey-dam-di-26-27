package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MyIcon(modifier: Modifier = Modifier){
    Icon(
        imageVector = Icons.Default.Favorite,
        contentDescription = "Favourite",
        tint = Color.Red,
        modifier = Modifier.size(32.dp)
    )
}
@Composable
@Preview
fun MyPreviewMyIcon(){
    MyIcon()
}