package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Checkbox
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
fun Exercise42(){
    var size by rememberSaveable{ mutableStateOf("Small") }
    var milk by rememberSaveable{mutableStateOf("Whole") }
    var sugar by rememberSaveable{mutableStateOf(false) }
    var extraShot by rememberSaveable{mutableStateOf(false) }

    Exercise42Content(
        size = size, milk = milk, sugar = sugar, extraShot = extraShot,
        onSizeChange = {size = it}, onMilkChange = {milk = it},
        onSugarChange = {sugar = it}, onExtraShotChange = {extraShot = it}
        )
}
@Composable
fun Exercise42Content(
    size: String, milk: String, sugar: Boolean, extraShot: Boolean,
    onSizeChange: (String) -> Unit, onMilkChange: (String) -> Unit,
    onSugarChange: (Boolean) -> Unit, onExtraShotChange: (Boolean) ->Unit
){

    val extras = listOfNotNull(
        if(sugar) "sugar" else null,
        if (extraShot) "extra shot" else null
    )
    val withExtras = if (extras.isEmpty()) "" else ", with ${extras.joinToString(" and ")}"
    val summary = "$size coffee, ${milk.lowercase()} milk$withExtras"
    Column(Modifier.padding(8.dp)){
        Text("Order your coffee")
        Spacer(Modifier.size(8.dp))
        Text("Size:")
        RadioGroup(listOf("Small", "Medium", "Large"),size, onSelect = onSizeChange)
        Spacer(Modifier.size(8.dp))
        Text("Milk:")
        RadioGroup(listOf("Whole", "Skimmed", "Oat"),milk, onSelect = onMilkChange)
        CheckboxRow("Sugar",sugar, onCheckedChange = onSugarChange)
        CheckboxRow("Extra shot",extraShot, onCheckedChange =onExtraShotChange )
        Text("Your order is: $summary")
    }
}


@Preview
@Composable
fun MyPreviewExercise42(){
   Exercise42()
}
