package com.example.serviceinteractionalevtina.data

import io.reactivex.rxjava3.core.Single
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserDataManager(private val repository: UserRepository) {

    // Загрузка через Callback
    fun loadWithCallback(
        onSuccess: (List<User>) -> Unit,
        onError: (String) -> Unit
    ) {
        val call = repository.getUsersCallback()

        call.enqueue(object : Callback<List<User>> {
            override fun onResponse(
                call: Call<List<User>>,
                response: Response<List<User>>
            ) {
                if (response.isSuccessful) {
                    val users = response.body() ?: emptyList()
                    onSuccess(users)
                } else {
                    onError("HTTP ошибка: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                onError("Ошибка сети: ${t.message ?: "неизвестная ошибка"}")
            }
        })
    }

    // Загрузка через RxJava
    fun loadWithRxJava(): Single<List<User>> {
        return repository.getUsersRxJava()
    }
}