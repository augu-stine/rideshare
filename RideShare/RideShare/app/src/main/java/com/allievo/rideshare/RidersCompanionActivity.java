package com.allievo.rideshare;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.Companion;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.RideCompanionAdapter;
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

public class RidersCompanionActivity extends AppCompatActivity {

    private static final String TAG = "RidersCompanionActivity";

    private ArrayList<Companion> companions;
    private RecyclerView companionsRV;
    private String ip, ride_id, rider_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riders_companion);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();

        initViews();

        rider_id = preference.getUID();
//        rider_id = getIntent().getStringExtra("rider_id");
        ride_id = getIntent().getStringExtra("ride_id");

        loadCompanions();

    }

    private void loadCompanions() {

        companions = new ArrayList<>();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/ride_companion.php", response -> {

            Log.d(TAG, "loadCompanions: "+response);

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");

                if (status.equals("success")) {
                    JSONArray jsonArray = jsonObject.getJSONArray("companions");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String id = object.getString("id");
                        String ride_id = object.getString("ride_id");
                        String rider_id = object.getString("rider_id");
                        String seeker_id = object.getString("seeker_id");
                        String seeker_name = object.getString("seeker_name");
                        String seeker_phone = object.getString("seeker_phone");
                        String start = object.getString("start");
                        String end = object.getString("end");
                        String slat = object.getString("slat");
                        String slon = object.getString("slon");
                        String elat = object.getString("elat");
                        String elon = object.getString("elon");
                        String polyline = object.getString("polyline");
                        String date_time = object.getString("date_time");

                        Companion companion = new Companion(id, ride_id, rider_id, seeker_id, seeker_name, seeker_phone, start, end, slat, slon, elat, elon, polyline, date_time);
                        companions.add(companion);

                    }

                    RideCompanionAdapter adapter = new RideCompanionAdapter(companions, this);
                    companionsRV.setAdapter(adapter);

                }else{
                    String message = jsonObject.getString("message");
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Log.d(TAG, "loadCompanions: "+error);
        }){
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("ride_id", ride_id);
                params.put("rider_id", rider_id);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    private void initViews() {

        companionsRV = findViewById(R.id.companionsRecyclerView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        companionsRV.setLayoutManager(layoutManager);

    }

}