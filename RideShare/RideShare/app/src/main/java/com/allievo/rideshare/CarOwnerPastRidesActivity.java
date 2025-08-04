package com.allievo.rideshare;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.FamilyRidesAdapter;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CarOwnerPastRidesActivity extends AppCompatActivity {

    private static final String TAG = "CarOwnerUpcomingRidersA";
    private RecyclerView familyPastRidesRV;
    private ArrayList<FamilyRides> rides = new ArrayList<>();
    private String ip, uid;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_car_owner_past_rides);
        
        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadPastRides();
        
    }


    private void loadPastRides() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_past_rides.php", response -> {

            rides = new ArrayList<>();

            Log.d(TAG, "loadPastRides: "+response);

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if (status.equals("success")) {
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
                        String dateTime = ride.getString("date_time");
                        String price = ride.getString("price");

                        rides.add(new FamilyRides(id, vehicle, from_location, to_location, slat, slon, elat, elon, route, dateTime, price));
                    }
                    familyPastRidesRV.setAdapter(new FamilyRidesAdapter(rides, this, "past"));
                }else{
                    Toast.makeText(this, "No Past rides", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }


        }, error -> {
            Log.d(TAG, "loadUpcomingRides: "+error);
            Toast.makeText(this, "No upcoming rides", Toast.LENGTH_SHORT).show();
        }){
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    private void initViews() {

        familyPastRidesRV = findViewById(R.id.familyPastRidesRecyclerView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        familyPastRidesRV.setLayoutManager(layoutManager);

    }
    
}