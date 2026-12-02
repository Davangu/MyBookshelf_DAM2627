package com.davangu.mybookshelf.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun HomeScreen(userName: String) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.Cyan),
        contentAlignment = Alignment.CenterEnd) {
        Text(userName)
    }
}