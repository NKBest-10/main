package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button; // แก้ไข: เพิ่ม import สำหรับ Button
import android.content.Intent; // แก้ไข: เพิ่ม import สำหรับ Intent
import android.view.View; // แก้ไข: เพิ่ม import สำหรับ View

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity { // แก้ไข: ลบวงเล็บปีกกาที่เกินมา
    Button desktopbutton; // ประกาศตัวแปรนอก onCreate()

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // กำหนดค่าปุ่มหลังจากเรียก setContentView() แล้ว
        desktopbutton = findViewById(R.id.desktop);
        desktopbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,MainActivity2.class);
                startActivity(intent);
            }
        });
    }
}