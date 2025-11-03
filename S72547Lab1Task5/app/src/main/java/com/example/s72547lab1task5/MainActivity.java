package com.example.s72547lab1task5; // Ensure this package name matches your project

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This is the essential line to display your layout:
        setContentView(R.layout.activity_main);
    }
}