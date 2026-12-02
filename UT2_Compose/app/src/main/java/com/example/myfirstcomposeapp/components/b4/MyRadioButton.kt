package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MyRadioButton(modifier: Modifier = Modifier){
    val options = listOf("Small", "Medium", "Large", "X-Large")
    var selected by rememberSaveable{ mutableStateOf("Medium") }

    Column(
        modifier = Modifier
            .selectableGroup()
            .padding(16.dp)
    ){
        options.forEach {
            option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (option == selected),
                        onClick = {selected = option},
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ){
                RadioButton(
                    selected = (option == selected),
                    onClick = null
                )
                Text(option, modifier = Modifier.padding(start = 8.dp))

            }
        }
        Text("You chose: $selected")

    }
}

@Composable
fun RadioGroup(
    options: List<String>,
    selected: String,
    modifier: Modifier = Modifier,
    onSelect: (String) -> Unit,
){
    Column(modifier = modifier.selectableGroup()){
        options.forEach {
            option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (option == selected),
                        onClick = {onSelect(option)},
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ){
                RadioButton(selected = (option == selected), onClick = null)
                Text(option, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}
@Composable
fun SizeScreen(){
    var size by rememberSaveable{mutableStateOf("Medium") }
    Column(modifier = Modifier.padding(16.dp)){
        RadioGroup(options=listOf("Small", "Medium", "Large"), size){size = it}
        Text("You chose: $size")

    }
}
@Preview
@Composable
fun MyPreviewRadioButton(){
    //MyRadioButton()
    SizeScreen()
}
