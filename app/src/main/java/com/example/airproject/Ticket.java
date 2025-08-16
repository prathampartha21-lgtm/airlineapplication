package com.example.airproject;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Ticket extends AppCompatActivity {
    DBHelper dbHelper;
    TextView textViewTickets;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ticket);
        textViewTickets = findViewById(R.id.textViewTickets);
        dbHelper = new DBHelper(this);

        displayTickets();
    }

    private void displayTickets() {
        Cursor cursor = dbHelper.getAllTickets();
        if (cursor.getCount() == 0) {
            textViewTickets.setText("No tickets found.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (cursor.moveToNext()) {
            builder.append("Ticket ID: ").append(cursor.getInt(0)).append("\n")
                    .append("Passenger: ").append(cursor.getString(1)).append("\n")
                    .append("Boarding: ").append(cursor.getString(2)).append("\n")
                    .append("Deboarding: ").append(cursor.getString(3)).append("\n")
                    .append("Age: ").append(cursor.getInt(4)).append("\n")
                    .append("Gender: ").append(cursor.getString(5)).append("\n")
                    .append("Nationality: ").append(cursor.getString(6)).append("\n")
                    .append("Passport ID: ").append(cursor.getString(7)).append("\n")
                    .append("-----------------------------\n");
        }
        cursor.close();

        textViewTickets.setText(builder.toString());
    }
}
