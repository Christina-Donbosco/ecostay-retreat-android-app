package com.example.ecostay;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;

public class BookRoomsActivity extends AppCompatActivity {

    Button btnAddRoom1, btnAddRoom2, btnAddRoom3;
    FirebaseDatabase database;
    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bookroom);

        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseApp.initializeApp(this);
        }


        // Initialize Firebase
        database = FirebaseDatabase.getInstance("https://ecostayapp-1f91e-default-rtdb.firebaseio.com/");
        ref = database.getReference("Bookings");

        btnAddRoom1 = findViewById(R.id.btnAddRoom1);
        btnAddRoom2 = findViewById(R.id.btnAddRoom2);
        btnAddRoom3 = findViewById(R.id.btnAddRoom3);

        // Connection listener to check Firebase status
        DatabaseReference connectedRef = FirebaseDatabase.getInstance().getReference(".info/connected");
        connectedRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull com.google.firebase.database.DataSnapshot snapshot) {
                Boolean connected = snapshot.getValue(Boolean.class);
                if (connected != null && connected) {
                    Toast.makeText(BookRoomsActivity.this, "Connected to Firebase ✅", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(BookRoomsActivity.this, "Not connected to Firebase ❌", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(BookRoomsActivity.this, "Firebase error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        //Room Booking Buttons
        btnAddRoom1.setOnClickListener(v -> {
            String bookingId = ref.push().getKey();
            ref.child(bookingId).setValue("Eco Deluxe Room - Booked by Guest123");
            Toast.makeText(this, "Eco Deluxe Room Booked Successfully!", Toast.LENGTH_SHORT).show();
        });

        btnAddRoom2.setOnClickListener(v -> {
            String bookingId = ref.push().getKey();
            ref.child(bookingId).setValue("Mountain View Suite - Booked by Guest123");
            Toast.makeText(this, "Mountain View Suite Booked Successfully!", Toast.LENGTH_SHORT).show();
        });

        btnAddRoom3.setOnClickListener(v -> {
            String bookingId = ref.push().getKey();
            ref.child(bookingId).setValue("Family Cottage - Booked by Guest123");
            Toast.makeText(this, "Family Cottage Booked Successfully!", Toast.LENGTH_SHORT).show();
        });

    }
}
