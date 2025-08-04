package com.allievo.rideshare;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DriverHomeActivity extends AppCompatActivity {

    private static final String TAG = "DriverHomeActivity";
    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    private FusedLocationProviderClient fusedLocationClient;
    private String latitude, longitude, city;
    private String ip, uid;
    private CardView setCurrentLocationCV, incomingRequestCV, rideHistoryCV, acceptedRidesCV, myProfileCV, feedbackCV, complaintsCV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_home);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Check permission
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // Request permission
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST);
        } else {
            getCurrentLocation();
        }

        initViews();

        setCurrentLocationCV.setOnClickListener(v -> {
            setCurrentLocation();
        });

        incomingRequestCV.setOnClickListener(v -> {
            startActivity(new Intent(DriverHomeActivity.this, DriverIncomingRequestActivity.class));
        });

        acceptedRidesCV.setOnClickListener(v -> {
            startActivity(new Intent(DriverHomeActivity.this, DriverUpcomingRidesActivity.class));
        });

        rideHistoryCV.setOnClickListener(v -> {
            startActivity(new Intent(DriverHomeActivity.this, DriverPastRidesActivity.class));
        });

        myProfileCV.setOnClickListener(v -> {
            startActivity(new Intent(DriverHomeActivity.this, DriverProfileActivity.class));
        });

        feedbackCV.setOnClickListener(v ->{
            Intent intent = new Intent(DriverHomeActivity.this, FeedbackActivity.class);
            intent.putExtra("user_type", "driver");
            startActivity(intent);
        });

        complaintsCV.setOnClickListener(v ->{
            Intent intent = new Intent(DriverHomeActivity.this, ComplaintsActivity.class);
            intent.putExtra("user_type", "driver");
            startActivity(intent);
        });

    }

    private void setCurrentLocation() {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/driver_set_location.php", response -> {

            Log.d(TAG, "setCurrentLocation: "+response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    Toast.makeText(DriverHomeActivity.this, "Location Updated", Toast.LENGTH_SHORT).show();
                }else {
                    Toast.makeText(DriverHomeActivity.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("lat", latitude);
                params.put("lng", longitude);
                params.put("city", city);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(DriverHomeActivity.this);
        queue.add(request);

    }

    private void initViews() {

        setCurrentLocationCV = findViewById(R.id.setCurrentLocationCV);
        incomingRequestCV = findViewById(R.id.incomingRequestCV);
        rideHistoryCV = findViewById(R.id.rideHistoryCV);
        acceptedRidesCV = findViewById(R.id.acceptedRidesCV);
        myProfileCV = findViewById(R.id.myProfileCV);
        feedbackCV = findViewById(R.id.feedbackCV);
        complaintsCV = findViewById(R.id.complaintsCV);
    }

    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        double lat = location.getLatitude();
                        double lng = location.getLongitude();
                        latitude = String.valueOf(lat);
                        longitude = String.valueOf(lng);
                        getLocationName(latitude, longitude);
//                        Toast.makeText(this, "Lat: " + lat + ", Lng: " + lng, Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "Location not available", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void getLocationName(String lat, String lng) {

        Geocoder geocoder = new Geocoder(this, Locale.getDefault());

        try {
            List<Address> addresses = geocoder.getFromLocation(Double.parseDouble(lat), Double.parseDouble(lng), 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);

                String locationName = address.getAddressLine(0); // Full address
                city = address.getLocality();
                String state = address.getAdminArea();
                String country = address.getCountryName();

//                Toast.makeText(this, "Address: " + locationName, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "No address found", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Geocoder error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST && grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation();
        } else {
            Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
        }
    }
}