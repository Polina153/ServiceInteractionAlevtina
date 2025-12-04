package com.example.serviceinteractionalevtina.data

import io.reactivex.rxjava3.core.Single
import retrofit2.Call
import retrofit2.http.GET

interface IDataSource {

    @GET("users")
    fun getUsersCallback(): Call<List<User>>

    @GET("users")
    fun getUsersRxJava(): Single<List<User>>
}