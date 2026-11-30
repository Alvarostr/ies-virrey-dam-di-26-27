package com.example.myfirstcomposeapp.exercises.b4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
@Composable
fun Exercise41(){
    var notifications by rememberSaveable{ mutableStateOf(true) }
    var terms by rememberSaveable{mutableStateOf(false) }
    var welcomed by rememberSaveable {mutableStateOf(false) }

    Exercise41Content(
        notifications = notifications,
        terms = terms,
        welcomed = welcomed,
        onSwitchNotifications = {notifications = it},
        onCheckedTerms = {terms = it},
        onClickContinue = { welcomed = true}
    )
}
@Composable

fun Exercise41Content(
    notifications:Boolean,
    terms:Boolean,
    welcomed: Boolean,
    onSwitchNotifications:(Boolean)->Unit,
    onCheckedTerms:(Boolean) ->Unit,
    onClickContinue:() -> Unit
) {
    Column() {
        Row(verticalAlignment = Alignment.CenterVertically)
        {
            Switch(
                checked = notifications,
                onCheckedChange = onSwitchNotifications
            )
            Text("Notifications")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = terms, onCheckedChange = onCheckedTerms)
            Text("I accept the terms. ")
        }
        Button(
            onClick = onClickContinue,
            enabled = terms
        )
        {
            Text("Continue")
        }
        Text("Notifications: ${if (notifications) "ON" else "OFF"}")
        if(welcomed && notifications){
            Text("WELCOME!")
        }


    }
}



@Preview
@Composable
fun MyPreviewExercise41A() {
    Exercise41()
}
@Preview
@Composable
fun MyPreviewExercise41B(){
    //Exercise41()
}
