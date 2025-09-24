package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class User_Guide extends AppCompatActivity {
    Button button_Home3;
    TextView textViewalert ;
    AlertDialog.Builder alert ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_guide);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        button_Home3 = findViewById(R.id.button_Home3);
        button_Home3.setOnClickListener(v -> {
            Intent homes = new Intent(User_Guide.this, MainActivity2.class);
            startActivity(homes);
        });
        alert = new AlertDialog.Builder(this);
        textViewalert = findViewById(R.id.textView2);
        textViewalert.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                alert.setTitle("What Are You Touch???");
                alert.setMessage("Touch >_<");
                alert.setCancelable(true);
                alert.show();
                return false;
            }
        });
    }
}