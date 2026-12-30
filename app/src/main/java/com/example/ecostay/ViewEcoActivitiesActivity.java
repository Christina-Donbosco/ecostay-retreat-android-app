package com.example.ecostay;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ViewEcoActivitiesActivity extends AppCompatActivity {

    Button btnJoinActivity1, btnJoinActivity2, btnJoinActivity3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.viewecoactivities);

        btnJoinActivity1 = findViewById(R.id.btnJoinActivity1);
        btnJoinActivity2 = findViewById(R.id.btnJoinActivity2);
        btnJoinActivity3 = findViewById(R.id.btnJoinActivity3);

        btnJoinActivity1.setOnClickListener(v ->
                Toast.makeText(this, "You’ve joined the Nature Walk successfully!", Toast.LENGTH_SHORT).show()
        );

        btnJoinActivity2.setOnClickListener(v ->
                Toast.makeText(this, "You’ve joined the Recycling Workshop successfully!", Toast.LENGTH_SHORT).show()
        );

        btnJoinActivity3.setOnClickListener(v ->
                Toast.makeText(this, "You’ve joined the Organic Gardening session successfully!", Toast.LENGTH_SHORT).show()
        );
    }
}
