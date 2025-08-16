package com.example.airproject;

import static android.text.TextUtils.isEmpty;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etuser,etpass;
    Button btnlogin;
    TextView tvregist;
    DBHelper db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        etuser = findViewById(R.id.etusername);
        etpass = findViewById(R.id.etpassword);
        btnlogin = findViewById(R.id.loginBtn);
        tvregist = findViewById(R.id.registerLink);

        db = new DBHelper(this);
        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = etuser.getText().toString();
                String pass = etpass.getText().toString();
                boolean userExists = db.checkUser(user, pass);
                if(user.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(MainActivity.this,"All fields are required!!!",Toast.LENGTH_LONG).show();
                }
                else if (userExists) {
                    Intent i3 = new Intent(MainActivity.this, HomeActivity.class);
                    startActivity(i3);
                }
                else{
                    Toast.makeText(MainActivity.this,"Please!! register to proceed",Toast.LENGTH_LONG).show();
                }
            }
        });
        tvregist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2 = new Intent(MainActivity.this,Register.class);
                startActivity(i2);
            }
        });
    }
}