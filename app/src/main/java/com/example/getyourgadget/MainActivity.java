package com.example.getyourgadget;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    private MaterialButton btnMobilePhone, btnLaptop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnMobilePhone = findViewById(R.id.btnMobilePhone);
        btnLaptop = findViewById(R.id.btnLaptop);

        // Set click listeners using lambda expressions
        btnMobilePhone.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MobileActivity.class);
            startActivity(intent);
        });

        btnLaptop.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LaptopActivity.class);
            startActivity(intent);
        });
    }
}