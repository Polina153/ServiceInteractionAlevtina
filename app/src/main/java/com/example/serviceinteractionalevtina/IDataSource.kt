package com.example.serviceinteractionalevtina

import io.reactivex.rxjava3.core.Single
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

/*interface IDataSource {

    @GET("/users")
    fun getUsers(): Single<List<GithubUser>>

 *//*
    @GET("users")
    fun loadUsers(): Single<List<User>>

    @GET("users/{login}")
    fun loadUser(@Path("login") login: String): Single<User>
//...*//*
}*/

interface GitHubApi {
    @GET("users")
    fun getUsers(): Call<List<User>>
}