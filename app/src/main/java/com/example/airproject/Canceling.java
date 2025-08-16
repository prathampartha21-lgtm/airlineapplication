package com.example.airproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Canceling extends AppCompatActivity {

    EditText ticketIdInput;
    Button cancelBtn;
    TextView result;
    DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_canceling);

        ticketIdInput = findViewById(R.id.ticketId);
        cancelBtn = findViewById(R.id.cancelBtn);
        result = findViewById(R.id.result);

        db = new DBHelper(this);
        cancelBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = Integer.parseInt(ticketIdInput.getText().toString());
                if (db.deleteTicket(id)) {
                    result.setText("Ticket Cancelled Successfully!");
                } else {
                    result.setText("Ticket Not Found!");
                }
            }
        });
    }
}

