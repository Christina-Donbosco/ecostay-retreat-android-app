package com.example.ecostay;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EcoTipsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ecotips);

        Toast.makeText(this, "Eco-friendly lifestyle tips loaded 🌱", Toast.LENGTH_SHORT).show();
    }
}
