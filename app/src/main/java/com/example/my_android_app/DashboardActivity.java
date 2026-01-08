package com.example.my_android_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    private Button btnProfile, btnGadget, btnAgama, btnCalculator, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

//        Assign Variable from layout to Java
        btnProfile = findViewById(R.id.btnProfile);
        btnGadget = findViewById(R.id.btnGadget);
        btnAgama = findViewById(R.id.btnAgama);
        btnCalculator = findViewById(R.id.btnCalc);
        btnLogout = findViewById(R.id.btnLogout);

//        Give Action to each button with intent click trigger
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Action intent, connect from dashboard to profile
                Toast.makeText(getApplicationContext(), "Akses Profile...", Toast.LENGTH_LONG).show();
                Intent profile = new Intent(DashboardActivity.this, profileActivity.class);
                startActivity(profile);
            }
        });

        // Give Action to each button with intent click trigger
        btnGadget.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//              Action intent, connect from dashboard to profile
                Toast.makeText(getApplicationContext(), "Akses Gadget...", Toast.LENGTH_LONG).show();
                Intent gadget = new Intent(DashboardActivity.this, GadgetActivity.class);
                startActivity(gadget);
            }
        });

        // Give Action to each button with intent click trigger
        btnAgama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//              Action intent, connect from dashboard to profile
                Toast.makeText(getApplicationContext(), "Akses Agama...", Toast.LENGTH_LONG).show();
                Intent agama = new Intent(DashboardActivity.this, AgamaActivity.class);
                startActivity(agama);
            }
        });

        // Give Action to each button with intent click trigger
        btnCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//              Action intent, connect from dashboard to profile
                Toast.makeText(getApplicationContext(), "Akses Kalkulator...", Toast.LENGTH_LONG).show();
                Intent calculator = new Intent(DashboardActivity.this, CalculatorActivity.class);
                startActivity(calculator);
            }
        });
    }
}