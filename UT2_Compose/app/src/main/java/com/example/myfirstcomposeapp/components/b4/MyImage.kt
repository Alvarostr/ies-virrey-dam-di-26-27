package com.example.myfirstcomposeapp.components.b4


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstcomposeapp.R


@Composable
fun LogoComposeImage(){
    Image(
        painter = painterResource(id = R.drawable.jetpack_compose_logo),
        contentDescription = "The JectPack Compose Logo",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
    )
}


@Preview
@Composable
fun MyPreviewImage(){
    LogoComposeImage()
}