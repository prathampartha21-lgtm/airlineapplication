package com.example.airproject;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class Availability extends AppCompatActivity {
    TextView tvdate,tvres;
    Button btncheck,btnback;
    ImageView imgcalendar;
    Spinner spboard,spdeboard;
    String date;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_availability);
        tvdate = findViewById(R.id.textViewdate);
        tvres = findViewById(R.id.textViewresult);
        btncheck = findViewById(R.id.book);
        imgcalendar = findViewById(R.id.imageViewcalendar);
        spboard = findViewById(R.id.spinnerboard);
        spdeboard = findViewById(R.id.spinnerdeboard);

        String [] Board  = {"Agartala","Ahmedabad","Amritsar","Bengaluru","Bhubaneswar","Bhopal","Chandigarh","Chennai","Coimbatore","Dehradun","Delhi","Dimapur","Goa","Gorakhpur","Guwahati","Hubli","Hyderabad","Imphal","Indore","Jabalpur","Jaipur","Jammu","Kolkata","Kozhikode","Lucknow","Madurai","Mangaluru","Mumbai","Nagpur","Patna","Pune","Raipur","Ranchi","Srinagar","Surat","Thiruvananthapuram","Tiruchirappalli","Tuticorin","Udaipur","Vadodara","Varanasi","Vijayawada","Visakhapatnam","Jodhpur","Belagavi"};
        ArrayAdapter adapter1 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,Board);
        spboard.setAdapter(adapter1);

        String [] dest = {"Agartala","Ahmedabad","Amritsar","Bengaluru","Bhubaneswar","Bhopal","Chandigarh","Chennai","Coimbatore","Dehradun","Delhi","Dimapur","Goa","Gorakhpur","Guwahati","Hubli","Hyderabad","Imphal","Indore","Jabalpur","Jaipur","Jammu","Kolkata","Kozhikode","Lucknow","Madurai","Mangaluru","Mumbai","Nagpur","Patna","Pune","Raipur","Ranchi","Srinagar","Surat","Thiruvananthapuram","Tiruchirappalli","Tuticorin","Udaipur","Vadodara","Varanasi","Vijayawada","Visakhapatnam","Jodhpur","Belagavi"};
        ArrayAdapter adapter2 = new ArrayAdapter(this,android.R.layout.simple_spinner_item, dest);
        spdeboard.setAdapter(adapter2);

        imgcalendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(Availability.this, android.R.style.Theme_DeviceDefault_Dialog, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        tvdate.setText(date);
                    }
                }, year, month, day);
                dialog.show();
            }

        });
        btnback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Availability.this, HomeActivity.class);
            }
        });
        btncheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String source = spboard.getSelectedItem().toString();
                String destination = spdeboard.getSelectedItem().toString();
                if(source.equals(destination)){
                    tvres.setText("Please enter valid ports.");
                } else if(source.length()%2 == 0 && destination.length()%2 == 0) {
                    tvres.setText("AirAsia 7:42 \n Alliance Air 8:53 \n Deccan Herald 19:12 \n Go First 1:36 \n Indi Go 3:25 \n Spice Jet 23:10 \n Vistara 13:47 ");
                }else if(source.length()%2 == 1 || destination.length()%2 == 1) {
                    tvres.setText("AirAsia 7:42 \n Akasa Air 23:31 \n Alliance Air 19:53 \n Deccan Herald 6:45 \n Go First 1:36 \n Spice Jet 13:45 \n Vistara 9:41 ");
                }
                else if(source.length()%2 == 1 && destination.length()%2 == 1) {
                    tvres.setText("No Flights on this day");
                }
                else if(source.length()%2 == 1 && destination.length()%2 == 0) {
                    tvres.setText("");
                }
            }
        });
    }
}