package com.example.uimaterial

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ChipItem(
    text: String,
    onDismiss: () -> Unit,
) {

    InputChip(
        selected = true,
        onClick = { },
        label = { Text(text) },
        avatar = {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = null,
                modifier = Modifier.size(InputChipDefaults.AvatarSize)
            )
        },
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Remove",
                modifier = Modifier
                    .size(InputChipDefaults.AvatarSize)
                    .clickable { onDismiss() }
            )
        },
    )
}

@Composable
fun chip() {

    var showAndroid by remember { mutableStateOf(true) }
    var showWindows by remember { mutableStateOf(true) }
    var showIOS by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        if (showAndroid) {
            ChipItem(
                text = "Android",
                onDismiss = { showAndroid = false }
            )
        }

        if (showWindows) {
            ChipItem(
                text = "Windows",
                onDismiss = { showWindows = false }
            )
        }
        if (showIOS) {
            ChipItem(
                text = "IOS",
                onDismiss = { showIOS = false }
            )
        }
    }
}