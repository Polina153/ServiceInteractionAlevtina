package com.example.serviceinteractionalevtina.data

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int,
    val login: String,

    @SerializedName("avatar_url")
    val avatar_url: String,

    @SerializedName("html_url")
    val html_url: String
)