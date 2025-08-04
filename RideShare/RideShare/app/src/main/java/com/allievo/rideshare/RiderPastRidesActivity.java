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

import com.allievo.rideshare.ModelClass.RiderRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.RidersPastRidesAdapter;
import com.allievo.rideshare.adapter.RidersRidesAdapter;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RiderPastRidesActivity extends AppCompatActivity {


    private RecyclerView pastRidesRV;
    private ArrayList<RiderRides> rides;
    private String ip, uid;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rider_past_rides);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadPastRides();
        
    }



    private void loadPastRides() {

        rides =  new ArrayList<>();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/rider_past_rides.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("RIDERPASTRIDE", "onResponse: "+response);

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    if(status.equals("error")){
                        String message = jsonObject.getString("message");
                        Toast.makeText(RiderPastRidesActivity.this, ""+message, Toast.LENGTH_SHORT).show();
                        return;
                    }
                    JSONArray jsonArray = jsonObject.getJSONArray("rides");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String id = object.getString("id");
                        String rid = object.getString("rid");
                        String vehicle_type = object.getString("vehicle_type");
                        String start = object.getString("start");
                        String end = object.getString("end");
                        String slat = object.getString("slat");
                        String slon = object.getString("slon");
                        String elat = object.getString("elat");
                        String elon = object.getString("elon");
                        String date_time = object.getString("date_time");
                        String seats = object.getString("seats");
                        String route = object.getString("polyline");

                        rides.add(new RiderRides(id, rid, vehicle_type, start, end, slat, slon, elat, elon, seats, date_time, route));

                    }

                    RidersPastRidesAdapter adapter = new RidersPastRidesAdapter(rides, RiderPastRidesActivity.this);
                    pastRidesRV.setAdapter(adapter);

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(RiderPastRidesActivity.this, ""+error, Toast.LENGTH_SHORT).show();
            }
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

        pastRidesRV = findViewById(R.id.riderPastRidesRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        pastRidesRV.setLayoutManager(linearLayoutManager);


    }
}