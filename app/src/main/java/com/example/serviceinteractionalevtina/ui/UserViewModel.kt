package com.example.serviceinteractionalevtina.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.serviceinteractionalevtina.data.User
import com.example.serviceinteractionalevtina.data.UserDataManager
import com.example.serviceinteractionalevtina.data.UserRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers

class UserViewModel : ViewModel() {

    // Создаем UserDataManager
    private val dataManager = UserDataManager(UserRepository())
    private val compositeDisposable = CompositeDisposable()

    // LiveData для UI
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    // Загружаем через Callback
    fun loadUsersWithCallback() {
        _isLoading.value = true
        _errorMessage.value = null

        // Через UserDataManager
        dataManager.loadWithCallback(
            onSuccess = { users ->
                _isLoading.value = false
                _users.value = users
            },
            onError = { error ->
                _isLoading.value = false
                _errorMessage.value = error
            }
        )
    }

    // Загружаем через RxJava
    fun loadUsersWithRxJava() {
        _isLoading.value = true
        _errorMessage.value = null

        // Через UserDataManager
        val disposable = dataManager.loadWithRxJava()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { users ->
                    _isLoading.value = false
                    _users.value = users
                },
                { error ->
                    _isLoading.value = false
                    _errorMessage.value = "Ошибка RxJava: ${error.message}"
                }
            )

        compositeDisposable.add(disposable)
    }

    // Очищаем RxJava подписки
    override fun onCleared() {
        super.onCleared()
        compositeDisposable.dispose()
    }
}