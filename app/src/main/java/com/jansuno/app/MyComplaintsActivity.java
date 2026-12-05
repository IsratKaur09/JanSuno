package com.jansuno.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MyComplaintsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_complaints);

        Button btnTrack = findViewById(R.id.btnTrackMyComplaints);

        btnTrack.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyComplaintsActivity.this,
                    TrackComplaintActivity.class
            );
            intent.putExtra("complaintId", "JS2026001");
            startActivity(intent);
        });
    }
}