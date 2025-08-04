package com.allievo.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    Button riderBT, seekerBT, carOwnerBT, driverBT;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();

        riderBT.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, RiderLoginActivity.class));
        });

        seekerBT.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, SeekerLoginActivity.class));
        });

        carOwnerBT.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, CarOwnerLoginActivity.class));
        });

        driverBT.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, DriverLoginActivity.class));
        });
    }

    private void initViews() {

        riderBT = findViewById(R.id.riderButton);
        seekerBT = findViewById(R.id.seekerButton);
        carOwnerBT = findViewById(R.id.carOwnerButton);
        driverBT = findViewById(R.id.driverButton);


    }
}