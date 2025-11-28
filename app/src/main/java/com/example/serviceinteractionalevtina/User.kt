package com.example.serviceinteractionalevtina

import com.google.gson.annotations.Expose

/*data class User(
    @Expose val id: String? = null,
    @Expose val login: String? = null,
    @Expose val avatarUrl: String? = null
)*/

data class User(
    val login: String,
    val id: Int,
    val avatar_url: String,
    val html_url: String
)
