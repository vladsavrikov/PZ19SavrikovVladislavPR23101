package com.example.pr_19;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;

import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
 TextView timepick;
 Button btntime,btndate;
 Calendar dateandtime=Calendar.getInstance();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        timepick=findViewById(R.id.txt_date);
        btntime=findViewById(R.id.btndate1);
        btndate=findViewById(R.id.btndate2);
        btntime.setOnClickListener((View.OnClickListener) this);
        btndate.setOnClickListener((View.OnClickListener) this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void setInitialDateTime(){
        timepick.setText(DateUtils.formatDateTime(this,dateandtime.getTimeInMillis(),DateUtils.FORMAT_SHOW_DATE| DateUtils.FORMAT_SHOW_YEAR| DateUtils.FORMAT_SHOW_TIME));
    }
   @Override
    public void onClick(View view){
        switch(view.getId()){
            case R.id.btndate1:
                new DatePickerDialog(MainActivity.this,d,dateandtime.get(Calendar.YEAR),dateandtime.get(Calendar.MONTH),dateandtime.get(Calendar.DAY_OF_MONTH)).show(); break;
            case R.id.btndate2:
                new TimePickerDialog(MainActivity.this,t,dateandtime.get(Calendar.HOUR_OF_DAY),dateandtime.get(Calendar.MINUTE),true).show(); break;
        }
    };
    TimePickerDialog.OnTimeSetListener t = new TimePickerDialog.OnTimeSetListener(){
        public void onTimeSet(TimePicker view,int hourOfDay,int minute){
            dateandtime.set(Calendar.HOUR_OF_DAY,hourOfDay);
            dateandtime.set(Calendar.MINUTE,minute);
            setInitialDateTime();
        }

    };
    DatePickerDialog.OnDateSetListener d = new DatePickerDialog.OnDateSetListener(){
        public void onDateSet(DatePicker view,int year,int monthOfYear,int dayOfMonth){
            dateandtime.set(Calendar.YEAR,year);
            dateandtime.set(Calendar.MONTH,monthOfYear);
            dateandtime.set(Calendar.DAY_OF_MONTH,dayOfMonth);
            setInitialDateTime();

        }
    };
}