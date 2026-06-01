package com.example.jcmvvm.memes.viewmodel

import com.example.jcmvvm.entities.Meme

data class MemeUiState(val items: List<Meme> = emptyList(), val inProgress: Boolean = false)
