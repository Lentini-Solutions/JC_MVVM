package com.example.jcmvvm.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import com.example.jcmvvm.R
import com.example.jcmvvm.ui.theme.ProgressBackground

@Composable
fun ProcessingView(isProcessing: Boolean){
    if(isProcessing){
        Box(Modifier
            .fillMaxSize()
            .background(ProgressBackground)
            .clickable(interactionSource = null, indication = null){},
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}