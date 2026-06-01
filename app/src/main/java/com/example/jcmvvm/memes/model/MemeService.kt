package com.example.jcmvvm.memes.model

import com.example.jcmvvm.constants.Constants
import com.example.jcmvvm.entities.MemeResponse
import retrofit2.http.GET

interface MemeService {

    @GET("${Constants.BASE_URL}${Constants.PATH_MEMES}")
    suspend fun getAllMemes(): MemeResponse

}