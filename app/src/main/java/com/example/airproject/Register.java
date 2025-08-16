package com.example.airproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.QuickContactBadge;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {
    EditText etuser,etpass;
    Button btnreg;
    DBHelper db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        etuser = findViewById(R.id.etusername);
        etpass = findViewById(R.id.etpassword);
        btnreg = findViewById(R.id.btnSignup);
        db = new DBHelper(this);
        btnreg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = etuser.getText().toString();
                String pass = etpass.getText().toString();
                if (user.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(Register.this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                } else {
                    boolean checkUser = db.checkUser(user,pass);
                    if (!checkUser) {
                        boolean insert = db.insertUser(user, pass);
                        if (insert) {
                            Intent i = new Intent(Register.this, MainActivity.class);
                            startActivity(i);
                            Toast.makeText(Register.this, "Registered successfully", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(Register.this, "Registration failed", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(Register.this, "User already exists", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}