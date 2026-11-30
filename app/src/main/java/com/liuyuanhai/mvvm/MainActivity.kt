package com.liuyuanhai.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import android.widget.Button
import android.widget.TextView
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val userNameTextView = findViewById<TextView>(R.id.user_name_text_view)
        val loadUserButton = findViewById<Button>(R.id.load_user_button)

        loadUserButton.setOnClickListener {
            viewModel.loadUser()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.user.collect { user ->
                    userNameTextView.text = user?.userName ?: getString(R.string.user_name_placeholder)
                }
            }
        }
    }
}