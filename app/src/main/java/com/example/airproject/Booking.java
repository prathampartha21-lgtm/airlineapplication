package com.example.airproject;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Calendar;

public class Booking extends AppCompatActivity {
    EditText etname, etage, etgender, etnationality, etpassid;
    Spinner spboard,spdeboard;
    Button bookBtn;
    DBHelper db1;
    TextView tvdate,tvtime;
    String date,time;
    ImageView imgcal,imgclock;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_booking);

        etname = findViewById(R.id.name);
        etage = findViewById(R.id.age);
        etgender = findViewById(R.id.gender);
        etnationality = findViewById(R.id.nationality);
        etpassid = findViewById(R.id.passid);
        bookBtn = findViewById(R.id.book);
        spboard = findViewById(R.id.spinnerboard);
        spdeboard = findViewById(R.id.spinnerdeboard);
        tvdate = findViewById(R.id.textViewdate);
        tvtime = findViewById(R.id.time);
        imgcal = findViewById(R.id.imageViewcalendar);
        imgclock = findViewById(R.id.imageView);

        db1 = new DBHelper(this);
        String [] Board  = {"Agartala","Ahmedabad","Amritsar","Bengaluru","Bhubaneswar","Bhopal","Chandigarh","Chennai","Coimbatore","Dehradun","Delhi","Dimapur","Goa","Gorakhpur","Guwahati","Hubli","Hyderabad","Imphal","Indore","Jabalpur","Jaipur","Jammu","Kolkata","Kozhikode","Lucknow","Madurai","Mangaluru","Mumbai","Nagpur","Patna","Pune","Raipur","Ranchi","Srinagar","Surat","Thiruvananthapuram","Tiruchirappalli","Tuticorin","Udaipur","Vadodara","Varanasi","Vijayawada","Visakhapatnam","Jodhpur","Belagavi"};
        ArrayAdapter adapter1 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,Board);
        spboard.setAdapter(adapter1);

        String [] dest = {"Agartala","Ahmedabad","Amritsar","Bengaluru","Bhubaneswar","Bhopal","Chandigarh","Chennai","Coimbatore","Dehradun","Delhi","Dimapur","Goa","Gorakhpur","Guwahati","Hubli","Hyderabad","Imphal","Indore","Jabalpur","Jaipur","Jammu","Kolkata","Kozhikode","Lucknow","Madurai","Mangaluru","Mumbai","Nagpur","Patna","Pune","Raipur","Ranchi","Srinagar","Surat","Thiruvananthapuram","Tiruchirappalli","Tuticorin","Udaipur","Vadodara","Varanasi","Vijayawada","Visakhapatnam","Jodhpur","Belagavi"};
        ArrayAdapter adapter2 = new ArrayAdapter(this,android.R.layout.simple_spinner_item, dest);
        spdeboard.setAdapter(adapter2);
        imgcal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(Booking.this, android.R.style.Theme_DeviceDefault_Dialog, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        tvdate.setText(date);
                    }
                    }, year, month, day);
                dialog.show();
            }
        });
        imgclock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int hour = calendar.get(Calendar.HOUR_OF_DAY);
                int minute = calendar.get(Calendar.MINUTE);

                TimePickerDialog dialog1 = new TimePickerDialog(Booking.this, android.R.style.Theme_DeviceDefault_Dialog, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int selectedHour, int selectedMinute) {
                        time = String.format("%02d:%02d", selectedHour, selectedMinute);
                        tvtime.setText(time);
                    }
                    }, hour, minute, true);
                dialog1.show();
            }
        });

        bookBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String board = spboard.getSelectedItem().toString();
                String deboard = spdeboard.getSelectedItem().toString();
                String name = etname.getText().toString();
                String nation = etnationality.getText().toString();
                String age = etage.getText().toString();
                String gender = etgender.getText().toString();
                String passport = etpassid.getText().toString();
                if(!board.isEmpty() && !deboard.isEmpty() && !name.isEmpty() && !nation.isEmpty() && !age.isEmpty() && !gender.isEmpty() && !passport.isEmpty()) {
                    if (board.equals(deboard)) {
                        Toast.makeText(Booking.this,"Boarding and Deboarding cannot be done at the same ports",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        long id = db1.insertTicket(name,board,deboard,age,gender,nation,passport);
                        Toast.makeText(Booking.this,"Ticket "+id+"is booked successfully!!",Toast.LENGTH_SHORT).show();
                        Intent i =new Intent(Booking.this,HomeActivity.class);
                        startActivity(i);
                    }
                }
                else{
                    Toast.makeText(Booking.this,"All fields are required!!!",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}