package com.example.serviceinteractionalevtina

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.serviceinteractionalevtina.databinding.ActivityMainBinding
import com.example.serviceinteractionalevtina.ui.UserAdapter
import com.example.serviceinteractionalevtina.ui.UserViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupTabs()
        setupObservers()

        fetchUsers()
    }

    private fun fetchUsers() {
        val currentTab = binding.tabLayout.selectedTabPosition

        // В зависимости от выбранной вкладки вызываем нужный метод
        when (currentTab) {
            0 -> viewModel.loadUsersWithCallback()   // Callback
            1 -> viewModel.loadUsersWithRxJava()     // RxJava
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // TODO Сетапы тоже нужно в отдельные классы выносить?

    private fun setupRecyclerView() {
        binding.usersRecyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun setupTabs() {
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Callback"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("RxJava"))

        // Выбираем первую вкладку
        binding.tabLayout.selectTab(binding.tabLayout.getTabAt(0))

        // Обработчик смены вкладок
        binding.tabLayout.addOnTabSelectedListener(
            object : com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                    fetchUsers()
                }

                override fun onTabUnselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                    // Ничего не делаем
                }

                override fun onTabReselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                    fetchUsers()
                }
            }
        )
    }

    private fun setupObservers() {
        viewModel.users.observe(this, Observer { users ->
            users?.let {
                binding.usersRecyclerView.adapter = UserAdapter(it)
                showToast("Загружено ${it.size} пользователей")
            }
        })

        viewModel.isLoading.observe(this, Observer { isLoading ->
            if (isLoading) {
                showToast("Загрузка...")
            }
        })

        viewModel.errorMessage.observe(this, Observer { error ->
            error?.let {
                showToast("Ошибка: $it")
            }
        })
    }
}