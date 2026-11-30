package com.liuyuanhai.mvvm.javaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends ComponentActivity {
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView userNameTextView = findViewById(R.id.user_name_text_view);
        Button loadUserButton = findViewById(R.id.load_user_button);
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        viewModel.getUser().observe(this, user -> {
            if (user != null) {
                userNameTextView.setText(user.getUserName());
            }
        });
        viewModel.getError().observe(this, error -> {
            if (error != null) {
                userNameTextView.setText(R.string.fetch_user_failed);
            }
        });
        loadUserButton.setOnClickListener(view -> viewModel.loadUser());
    }
}
