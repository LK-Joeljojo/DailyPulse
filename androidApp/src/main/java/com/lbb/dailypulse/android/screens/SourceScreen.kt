package com.lbb.dailypulse.android.screens

import androidx.annotation.ContentView
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@Composable
fun SourceScreen (
    returnButtonClick: () -> Unit
) {
    Column() {
        SourceAppBar(
            returnButtonClick
        )
        //SourceContentView()
    }

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SourceAppBar(
    returnButtonClick: () -> Unit
){
    TopAppBar(
        title = {
            Text(text = "Sources")
        },
        navigationIcon = {
            IconButton(
                onClick = returnButtonClick
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "return button"
                )
            }
        }
    )
}