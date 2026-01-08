package com.example.my_android_app;

import android.content.Intent;
import android.os.Handler;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private int waktu = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

//        define new handler untuk menangani proses trigger waktu
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
//                Koding intent disini
                Intent splash = new Intent(MainActivity.this, LogicActivity.class);
                startActivity(splash);
                finish();
            }
        }, waktu);
    }
}