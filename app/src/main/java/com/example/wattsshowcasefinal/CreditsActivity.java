package com.example.wattsshowcasefinal;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.wattsshowcasefinal.databinding.ActivityCreditsBinding;

public class CreditsActivity extends AppCompatActivity {

    // !!!! CREDITS PAGE DISPLAY !!!!
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCreditsBinding binding = ActivityCreditsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // setup toolbar and back button listener
        setSupportActionBar(binding.toolbarCredits);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        binding.toolbarCredits.setNavigationOnClickListener(v -> finish());
        binding.btnBackToApp.setOnClickListener(v -> finish());
    }
}