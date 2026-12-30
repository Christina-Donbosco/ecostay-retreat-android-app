package com.example.ecostay;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class GuestDashboardActivity extends AppCompatActivity {

    Button btnBookRooms, btnLogout, btnEcoTips, btnViewActivities, btnViewBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.guestdashboard);

        btnBookRooms = findViewById(R.id.btnManageRooms);
        btnLogout = findViewById(R.id.btnLogout);
        btnViewActivities = findViewById(R.id.btnManageActivities);
        btnViewBookings = findViewById(R.id.btnViewBookings);
        btnEcoTips = findViewById(R.id.btnEcoTips);

        btnBookRooms.setOnClickListener(v ->{
            Intent intent = new Intent(GuestDashboardActivity.this, BookRoomsActivity.class);
            startActivity(intent);
        });

        btnViewActivities.setOnClickListener(v -> {
            Intent intent = new Intent(GuestDashboardActivity.this, ViewEcoActivitiesActivity.class);
            startActivity(intent);
        });

        btnViewBookings.setOnClickListener(v -> {
            Intent intent = new Intent(GuestDashboardActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });

        btnEcoTips.setOnClickListener(v -> {
            Intent intent = new Intent(GuestDashboardActivity.this, EcoTipsActivity.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Toast.makeText(GuestDashboardActivity.this, "You have been logged out ✅", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(GuestDashboardActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
        }

    }
