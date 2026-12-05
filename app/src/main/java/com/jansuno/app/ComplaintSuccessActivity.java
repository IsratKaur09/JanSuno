package com.jansuno.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ComplaintSuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaint_success);

        Button btnTrack = findViewById(R.id.btnTrackComplaint);
        Button btnHome = findViewById(R.id.btnBackHome);

        btnTrack.setOnClickListener(v -> {
            Intent intent = new Intent(ComplaintSuccessActivity.this,
                    TrackComplaintActivity.class);
            startActivity(intent);
        });

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(ComplaintSuccessActivity.this,
                    CategoryActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
