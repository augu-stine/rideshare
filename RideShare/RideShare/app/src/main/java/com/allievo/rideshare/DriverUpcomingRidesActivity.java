package com.allievo.rideshare;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.DriverRequestAdapter;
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

public class DriverUpcomingRidesActivity extends AppCompatActivity {

    private static final String TAG = "DriverUpcomingRidesActivity";
    private RecyclerView rvDriverRequest;
    private String ip, uid;
    private ArrayList<FamilyRides> familyRides;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_driver_upcoming_rides);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadUpcomingRides();

    }

    private void loadUpcomingRides() {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/driver_upcoming_rides.php",
                response -> {
                    familyRides = new ArrayList<>();
                    Log.d(TAG, "loadIncomingRequest: "+response);
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");
                        if(status.equals("success")){
                            JSONArray jsonArray = jsonObject.getJSONArray("requests");
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject data = jsonArray.getJSONObject(i);
                                String id = data.getString("ride_id");
                                String vehicle = data.getString("vehicle");
                                String from_location = data.getString("start");
                                String to_location = data.getString("end");
                                String slat = data.getString("slat");
                                String slon = data.getString("slon");
                                String elat = data.getString("elat");
                                String elon = data.getString("elon");
                                String route = data.getString("route");
                                String dateTime = data.getString("date_time");
                                String price = data.getString("price");
                                familyRides.add(new FamilyRides(id, vehicle, from_location, to_location, slat, slon, elat, elon, route, dateTime, price));
                            }

                            DriverRequestAdapter adapter = new DriverRequestAdapter(familyRides, this, "upcoming");
                            rvDriverRequest.setAdapter(adapter);

                        }else{
                            Log.d(TAG, "loadIncomingRequest: "+jsonObject.getString("message"));
                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                },error -> {

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("driver_id", uid);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);

    }

    private void initViews() {

        rvDriverRequest = findViewById(R.id.rvDriverRequest);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        rvDriverRequest.setLayoutManager(layoutManager);
    }
}