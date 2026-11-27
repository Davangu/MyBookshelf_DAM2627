package com.davangu.mybookshelf.screens

import androidx.compose.foundation.layout.Arrangement.Absolute.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(goToHome: (String) -> Unit, goToRegister: () -> Unit) {
    var userName by rememberSaveable { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center)
    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 40.dp),
            horizontalAlignment = CenterHorizontally,
            verticalArrangement = spacedBy(16.dp)
        ) {
            UserTextField(userName = userName, onTextChange = { userName = it })
            LoginButton(goToHome, userName)
        }
    }
}

@Composable
fun LoginButton(goToHome: (String) -> Unit, userName: String) {
    Button(
        onClick = { goToHome(userName) },
        content = { Text("LOG IN") }
    )
}

@Composable
fun UserTextField(userName:String, onTextChange: (String) -> Unit) {
    TextField(
        value = userName,
        onValueChange = { onTextChange(it) }
    )
}
