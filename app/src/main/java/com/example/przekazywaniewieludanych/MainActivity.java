package com.example.przekazywaniewieludanych;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "com.example.leekcjaa.NAME";
    public static final String EXTRA_AGE = "com.example.leekcjaa.AGE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button);
        EditText editTextImie = findViewById(R.id.editText1);
        EditText editTextWiek = findViewById(R.id.editText2);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);

                String imie = editTextImie.getText().toString();
                int wiek = Integer.parseInt(editTextWiek.getText().toString());

                intent.putExtra(EXTRA_NAME, imie);
                intent.putExtra(EXTRA_AGE, wiek);

                startActivity(intent);


            }
        });

    }
}