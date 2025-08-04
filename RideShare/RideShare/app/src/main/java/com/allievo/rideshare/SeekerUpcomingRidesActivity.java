package com.allievo.rideshare;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.SeekerUpcomingRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.SeekerRidesAdapter;
import com.android.volley.AuthFailureError;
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

public class SeekerUpcomingRidesActivity extends AppCompatActivity {

    private RecyclerView upcomingRidesRV;
    private ArrayList<SeekerUpcomingRides> upcomingRidesList;
    private String ip, uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seeker_upcoming_rides);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadUpcomingRides();

    }

    private void loadUpcomingRides() {

        upcomingRidesList = new ArrayList<>();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/seeker_upcoming_rides.php", response -> {

            try {
                JSONObject jsonObject = new JSONObject(response);
                String stat = jsonObject.getString("status");
                if(stat.equals("error")){
                    String message = jsonObject.getString("message");
                    Toast.makeText(this, ""+message, Toast.LENGTH_SHORT).show();
                    return;
                }

                JSONArray jsonArray = jsonObject.getJSONArray("rides");
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject object = jsonArray.getJSONObject(i);
                    String id = object.getString("id");
                    String ride_id = object.getString("ride_id");
                    String rider_id = object.getString("rider_id");
                    String seeker_id = object.getString("seeker_id");
                    String rider_name = object.getString("rider_name");
                    String rider_phone = object.getString("rider_phone");
                    String from_location = object.getString("start");
                    String to_location = object.getString("end");
                    String slat = object.getString("slat");
                    String slon = object.getString("slon");
                    String elat = object.getString("elat");
                    String elon = object.getString("elon");
                    String date_time = object.getString("date_time");
                    String route = object.getString("polyline");
                    String price = object.getString("price");

                    SeekerUpcomingRides upcomingRides = new SeekerUpcomingRides(id, ride_id, rider_id, seeker_id, rider_name, rider_phone, from_location, to_location, slat, slon, elat, elon, date_time, route, price);
                    upcomingRidesList.add(upcomingRides);
                }

                SeekerRidesAdapter adapter = new SeekerRidesAdapter( upcomingRidesList, this);
                upcomingRidesRV.setAdapter(adapter);

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }


        }, error -> {
            Log.d("*****", "loadUpcomingRides: "+error);
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);

    }

    private void initViews() {

        upcomingRidesRV = findViewById(R.id.upcomingRidesRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        upcomingRidesRV.setLayoutManager(linearLayoutManager);

    }
}