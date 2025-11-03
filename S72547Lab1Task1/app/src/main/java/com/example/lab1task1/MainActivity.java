package com.example.lab1task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This is the only line needed in Java to display your layout.
        setContentView(R.layout.activity_main);
    }
}