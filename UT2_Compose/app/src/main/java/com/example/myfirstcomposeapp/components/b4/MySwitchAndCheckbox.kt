package com.example.myfirstcomposeapp.components.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SwitchAndCheckBox(){
    var notifications by rememberSaveable { mutableStateOf(true) }
    var accepted by rememberSaveable {mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)){
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = notifications,
                onCheckedChange = {notifications = it}
            )
            Text(if(notifications) "Notifications ON" else "Notifications OFF")
        }
        Row(verticalAlignment = Alignment.CenterVertically){
            Checkbox(
                checked = accepted,
                onCheckedChange = {accepted = it}
            )
            Text("I accept the terms")
        }
    }
}

@Composable
fun Toppings(){
    var cheese by rememberSaveable{mutableStateOf(false) }
    var bacon by rememberSaveable{mutableStateOf(false) }
    var onion by rememberSaveable{mutableStateOf(false) }
    var total = listOf(cheese, bacon, onion).count{it}
    Column(modifier = Modifier.padding(16.dp)){
        CheckboxRow(text="Cheese", checked = cheese){ cheese = it}
        CheckboxRow(text = "Bacon", bacon) {bacon = it }
        CheckboxRow("Onion",onion){onion = it}
        Text("Toppings selected: $total")
    }
}

@Composable
fun Toppings2(){
    var cheese by rememberSaveable{mutableStateOf(false) }
    var bacon by rememberSaveable{mutableStateOf(false) }
    var onion by rememberSaveable{mutableStateOf(false) }
    var total = listOf(cheese, bacon, onion).count{it}
    val all = listOf(cheese, bacon, onion)
    val parentState = when{
        all.all {it} -> ToggleableState.On
        all.none {it} -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }
    Column(modifier = Modifier.padding(16.dp)){
        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically){
            TriStateCheckbox(
                state = parentState,
                onClick = {
                    val newValue = (parentState != ToggleableState.On)
                    cheese = newValue; bacon = newValue; onion = newValue
                }
            )
            Text("Seleccionar todo")

        }

        CheckboxRow(text="Cheese", checked = cheese){ cheese = it}
        CheckboxRow(text = "Bacon", bacon) {bacon = it }
        CheckboxRow("Onion",onion){onion = it}
        Text("Toppings selected: $total")
    }
}

@Composable
fun CheckboxRow(
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onCheckedChange: (Boolean) -> Unit
){
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ){
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(text)
    }

}
@Preview
@Composable

fun MyPreviewSwitchAndCheckbox(){
    //SwitchAndCheckBox()
}
@Preview
@Composable
fun MyPreviewCheckboxRow(){
    Toppings2()
}
