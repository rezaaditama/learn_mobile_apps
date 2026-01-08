package com.example.my_android_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LogicActivity extends AppCompatActivity {
    private EditText username, password;
    private Button btnLogin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_logic);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

    username = findViewById(R.id.edtUsername);
    password = findViewById(R.id.edtPassword);
    btnLogin = findViewById(R.id.btnLogin);

    btnLogin.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            doLogin();
        }
    });
    }

    private void doLogin() {
//        Get Input Value From Form Login
        String userKey = username.getText().toString();
        String passKey = password.getText().toString();

//        Conditional Login
        if (userKey.equals("admin") && passKey.equals("123")) {
            Toast.makeText(getApplicationContext(), "Login Success...", Toast.LENGTH_LONG);
            Intent dashboard_utama = new Intent(LogicActivity.this, DashboardActivity.class);
            startActivity(dashboard_utama);
        } else {
            AlertDialog.Builder builder = new AlertDialog.Builder(LogicActivity.this);
            builder.setMessage("Username atau Password Tidak Sesuai...").setNegativeButton("Coba Lagi", null).create().show();
        }
    }
}