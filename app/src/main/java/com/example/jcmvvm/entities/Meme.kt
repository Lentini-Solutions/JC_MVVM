package com.example.jcmvvm.entities

import com.google.gson.annotations.SerializedName

data class Meme(
    val id: Long,
    val name: String,
    val url: String,
    val height: Int,
    val width: Int,
    @SerializedName("box_count") val boxCount: Int
)
