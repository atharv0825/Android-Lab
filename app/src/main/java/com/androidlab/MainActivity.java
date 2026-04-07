package com.androidlab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnMultithreading, btnDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMultithreading = findViewById(R.id.btnMultithreading);
        btnDatabase = findViewById(R.id.btnDatabase);

        btnMultithreading.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MultithreadingActivity.class))
        );

        btnDatabase.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DatabaseActivity.class))
        );
    }
}