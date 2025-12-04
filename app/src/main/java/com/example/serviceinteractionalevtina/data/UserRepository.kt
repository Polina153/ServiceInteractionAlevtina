package com.example.serviceinteractionalevtina.data

import io.reactivex.rxjava3.core.Single
import retrofit2.Call

class UserRepository {

    private val api = ApiHolder.apiService

    fun getUsersCallback(): Call<List<User>> {
        return api.getUsersCallback()
    }

    fun getUsersRxJava(): Single<List<User>> {
        return api.getUsersRxJava()
    }
}