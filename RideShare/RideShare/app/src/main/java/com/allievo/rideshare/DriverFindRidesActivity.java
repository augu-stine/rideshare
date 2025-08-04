package com.allievo.rideshare;

import static androidx.core.location.LocationManagerCompat.getCurrentLocation;

import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.DriverNearbyRidesAdapter;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DriverFindRidesActivity extends AppCompatActivity {

    private static final String TAG = "DriverFindRidesActivity";
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;
    private FusedLocationProviderClient fusedLocationClient;
    private String ip, uid;
    private ArrayList<FamilyRides> ridesArrayList;
    private RecyclerView nearbyRidesRV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_driver_find_rides);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        getCurrentLocation();

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        searchForRides();

    }


    private void searchForRides() {

        ridesArrayList = new ArrayList<>();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://" + ip + "/rideshare/driver_find_rides.php", response -> {

            ridesArrayList = new ArrayList<>();

            Log.d(TAG, "searchForRides: "+response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray jsonArray = jsonObject.getJSONArray("rides");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject ride = jsonArray.getJSONObject(i);
                        String id = ride.getString("id");
                        String vehicle = ride.getString("model_name");
                        String from_location = ride.getString("start");
                        String to_location = ride.getString("end");
                        String slat = ride.getString("slat");
                        String slon = ride.getString("slon");
                        String elat = ride.getString("elat");
                        String elon = ride.getString("elon");
                        String route = ride.getString("polyline");
                        String date_time = ride.getString("date_time");
                        String price = ride.getString("price");

                        ridesArrayList.add(new FamilyRides(id, vehicle, from_location, to_location, slat, slon, elat, elon, route, date_time, price));
                    }

                    DriverNearbyRidesAdapter adapter = new DriverNearbyRidesAdapter(ridesArrayList, this);
                    nearbyRidesRV.setAdapter(adapter);

                }else{
                    String message = jsonObject.getString("message");
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, error -> {

            Toast.makeText(this, "Please try again!", Toast.LENGTH_SHORT).show();

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this,
                android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this,
                        android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Ask for permission
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
            return;
        }

        // Permissions granted
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            double lat = location.getLatitude();
                            double lon = location.getLongitude();
                            Toast.makeText(DriverFindRidesActivity.this,
                                    "Lat: " + lat + ", Lng: " + lon,
                                    Toast.LENGTH_LONG).show();
                            // Do something with location

                            Log.d("******", "onSuccess: "+lat+" : "+lon);
                        } else {
                            Toast.makeText(DriverFindRidesActivity.this,
                                    "Location not available. Try again.",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation(); // retry now
        } else {
            Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
        }
    }

    private void initViews() {

        nearbyRidesRV = findViewById(R.id.nearbyRidesRecyclerView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        nearbyRidesRV.setLayoutManager(layoutManager);
    }

}