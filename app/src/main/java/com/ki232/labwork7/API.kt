package com.ki232.labwork7

import com.google.gson.annotations.SerializedName
import retrofit.Call
import retrofit.Response
import retrofit.http.GET


interface API {
    @GET("posts/1")
    fun getFirstPost(): Call<Post>
}
data class Post(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    @SerializedName("userId") val userId: Int
)