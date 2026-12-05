package com.jansuno.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TrackComplaintActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_complaint);

        EditText etComplaintId = findViewById(R.id.etComplaintId);
        Button btnSearch = findViewById(R.id.btnSearchComplaint);
        LinearLayout layoutStatus = findViewById(R.id.layoutComplaintStatus);
        TextView tvStatus = findViewById(R.id.tvComplaintStatus);

        btnSearch.setOnClickListener(v -> {
            String id = etComplaintId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Please enter Complaint ID",
                        Toast.LENGTH_SHORT).show();
            } else if (id.equalsIgnoreCase("JS2026001")) {
                layoutStatus.setVisibility(android.view.View.VISIBLE);
                tvStatus.setText("Complaint ID: JS2026001\nStatus: Pending");
            } else {
                layoutStatus.setVisibility(android.view.View.GONE);
                Toast.makeText(this, "Complaint not found",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
