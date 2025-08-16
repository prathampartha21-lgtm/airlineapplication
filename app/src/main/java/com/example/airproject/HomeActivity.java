package com.example.airproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    Button btnbook, btnavail, btncancel, btnlogout, btndisplay;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        btnavail = findViewById(R.id.checkBtn);
        btnbook = findViewById(R.id.bookBtn);
        btncancel = findViewById(R.id.cancelBtn);
        btnlogout = findViewById(R.id.logoutBtn);
        btndisplay = findViewById(R.id.displayTicketsBtn); // NEW BUTTON

        btnavail.setOnClickListener(v -> {
            Intent i = new Intent(HomeActivity.this, Availability.class);
            startActivity(i);
        });

        btnbook.setOnClickListener(v -> {
            Intent i2 = new Intent(HomeActivity.this, Booking.class);
            startActivity(i2);
        });

        btncancel.setOnClickListener(v -> {
            Intent i4 = new Intent(HomeActivity.this, Canceling.class);
            startActivity(i4);
        });

        btnlogout.setOnClickListener(v -> {
            Intent i3 = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(i3);
        });

        btndisplay.setOnClickListener(v -> {
            Intent i5 = new Intent(HomeActivity.this, Ticket.class);
            startActivity(i5);
        });
    }
}
