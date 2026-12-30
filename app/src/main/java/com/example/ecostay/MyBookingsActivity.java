package com.example.ecostay;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MyBookingsActivity extends AppCompatActivity {

    Button btnEdit1, btnDelete1, btnEdit2, btnDelete2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mybookings);

        btnEdit1 = findViewById(R.id.btnEdit1);
        btnDelete1 = findViewById(R.id.btnDelete1);
        btnEdit2 = findViewById(R.id.btnEdit2);
        btnDelete2 = findViewById(R.id.btnDelete2);

        btnEdit1.setOnClickListener(v ->
                Toast.makeText(this, "Edit Eco Deluxe Room booking", Toast.LENGTH_SHORT).show());

        btnDelete1.setOnClickListener(v ->
                Toast.makeText(this, "Eco Deluxe Room booking deleted", Toast.LENGTH_SHORT).show());

        btnEdit2.setOnClickListener(v ->
                Toast.makeText(this, "Edit Recycling Workshop booking", Toast.LENGTH_SHORT).show());

        btnDelete2.setOnClickListener(v ->
                Toast.makeText(this, "Recycling Workshop booking deleted", Toast.LENGTH_SHORT).show());

        // Edit Button 1 → Go to Book Rooms page
        btnEdit1.setOnClickListener(v -> {
            Intent intent = new Intent(MyBookingsActivity.this, BookRoomsActivity.class);
            Toast.makeText(this, "Opening room booking page...", Toast.LENGTH_SHORT).show();
            startActivity(intent);
        });

        // Edit Button 2 → Go to Eco Activity page
        btnEdit2.setOnClickListener(v -> {
            Intent intent = new Intent(MyBookingsActivity.this, ViewEcoActivitiesActivity.class);
            Toast.makeText(this, "Opening eco activity page...", Toast.LENGTH_SHORT).show();
            startActivity(intent);
        });

    }
}
