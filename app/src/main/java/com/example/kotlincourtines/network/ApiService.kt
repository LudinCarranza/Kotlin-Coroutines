package com.example.kotlincourtines.network

import com.example.kotlincourtines.models.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}