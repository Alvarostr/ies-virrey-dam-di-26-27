package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable

fun ProfileCard(){
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ){
        Column(modifier = Modifier.padding(16.dp)){
            Text("Ana Garcia", style = MaterialTheme.typography.titleLarge)
            Text("2nd DAM Student")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("ana@example.com")
        }
        }
}
@Composable
@Preview
fun MyPreviewCard(){
    ProfileCard()
}