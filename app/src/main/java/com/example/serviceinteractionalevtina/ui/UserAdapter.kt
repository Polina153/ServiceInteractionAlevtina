package com.example.serviceinteractionalevtina.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.serviceinteractionalevtina.data.User
import com.example.serviceinteractionalevtina.R

class UserAdapter(private val users: List<User>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatar: ImageView = view.findViewById(R.id.avatarImageView)
        val login: TextView = view.findViewById(R.id.loginTextView)
        val url: TextView = view.findViewById(R.id.urlTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]

        holder.login.text = user.login
        holder.url.text = user.html_url

        Glide.with(holder.avatar.context)
            .load(user.avatar_url)
            .circleCrop()
            .into(holder.avatar)
    }

    override fun getItemCount() = users.size
}