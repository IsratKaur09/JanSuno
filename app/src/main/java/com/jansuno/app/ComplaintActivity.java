package com.jansuno.app;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FieldValue;

import java.util.HashMap;
import java.util.Map;

public class ComplaintActivity extends AppCompatActivity {

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_complaint);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        db = FirebaseFirestore.getInstance();

        EditText etCategory = findViewById(R.id.etCategory);
        EditText etTitle = findViewById(R.id.etTitle);
        EditText etDescription = findViewById(R.id.etDescription);
        EditText etLocation = findViewById(R.id.etLocation);
        Button btnSubmit = findViewById(R.id.btnSubmitComplaint);

        String selectedCategory =
                getIntent().getStringExtra("selectedCategory");

        if (selectedCategory != null) {
            etCategory.setText(selectedCategory);
        }

        btnSubmit.setOnClickListener(view -> {

            String category = etCategory.getText().toString().trim();
            String title = etTitle.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String location = etLocation.getText().toString().trim();

            if (category.isEmpty() || title.isEmpty()
                    || description.isEmpty() || location.isEmpty()) {
                Toast.makeText(this,
                        "Please fill in all the fields.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            btnSubmit.setEnabled(false);
            btnSubmit.setText("Submitting...");

            String complaintId = "JS" + System.currentTimeMillis();

            Map<String, Object> complaint = new HashMap<>();
            complaint.put("complaintId", complaintId);
            complaint.put("category", category);
            complaint.put("title", title);
            complaint.put("description", description);
            complaint.put("location", location);
            complaint.put("status", "Pending");
            complaint.put("createdAt", FieldValue.serverTimestamp());

            db.collection("complaints")
                    .document(complaintId)
                    .set(complaint)
                    .addOnSuccessListener(unused -> {

                        Intent intent = new Intent(
                                ComplaintActivity.this,
                                ComplaintSuccessActivity.class);

                        intent.putExtra("complaintId", complaintId);
                        startActivity(intent);
                        finish();
                    })
                    .addOnFailureListener(e -> {

                        btnSubmit.setEnabled(true);
                        btnSubmit.setText("Submit Complaint");

                        Toast.makeText(this,
                                "Submission failed: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                    });
        });
    }
}
