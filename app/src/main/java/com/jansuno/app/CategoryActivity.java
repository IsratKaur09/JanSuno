package com.jansuno.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        setCategoryClick(R.id.catCleaning, "Cleaning & Sanitation");
        setCategoryClick(R.id.catHealthcare, "Healthcare");
        setCategoryClick(R.id.catWater, "Water Supply");
        setCategoryClick(R.id.catRoads, "Roads & Infrastructure");
        setCategoryClick(R.id.catElectricity, "Electricity & Streetlights");
        setCategoryClick(R.id.catGeneral, "General");
        Button btnMyComplaints = findViewById(R.id.btnMyComplaints);

        btnMyComplaints.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryActivity.this,
                    MyComplaintsActivity.class);
            startActivity(intent);
        });
    }

    private void setCategoryClick(int viewId, String categoryName) {
        TextView category = findViewById(viewId);

        category.setOnClickListener(view -> {
            Intent intent = new Intent(CategoryActivity.this, ComplaintActivity.class);
            intent.putExtra("selectedCategory", categoryName);
            startActivity(intent);
        });
    }
}
