package com.example.serviceinteractionalevtina

import io.reactivex.rxjava3.core.Single
import retrofit2.Call

interface IGithubUsersRepo {
    //fun getUsers(): Single<List<GithubUser>>
    fun getUsers(): Call<List<GithubUser>>
}