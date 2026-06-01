package com.example.jcmvvm.memes.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jcmvvm.R
import com.example.jcmvvm.components.ProcessingView
import com.example.jcmvvm.entities.Meme
import com.example.jcmvvm.memes.viewmodel.MemeViewModel

@Preview(showSystemUi = true)
@Composable
fun MainPreview() {
    MainView(Modifier.padding(top = 24.dp))
}

@Composable
fun MainView(modifier: Modifier = Modifier, viewModel: MemeViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    Box(modifier) {
        Column {
            Text(text = stringResource(R.string.app_name))
            LazyVerticalGrid(
                columns = GridCells.Adaptive(
                    minSize = 96.dp
                ))
            {
                items(uiState.items.size){ index ->
                    val meme = uiState.items[index]
                    ItemMeme(modifier, meme)
                }
            }
        }

        AnimatedVisibility(visible = uiState.inProgress) {
            ProcessingView(uiState.inProgress)
        }
    }
}