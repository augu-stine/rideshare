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

import com.allievo.rideshare.ModelClass.RiderRequests;
import com.allievo.rideshare.ModelClass.RiderRides;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.RiderRequestsAdapter;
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

public class RiderIncomingRequestsActivity extends AppCompatActivity {

    private RecyclerView incomingRequestRV;
    private ArrayList<RiderRequests> riderRequests;
    private String ip, rid;
    private String ride_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rider_incoming_requests);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        rid = preference.getUID();

        ride_id = getIntent().getStringExtra("ride_id");

        initViews();

        loadIncomingRequests();

    }

    private void loadIncomingRequests() {

        riderRequests = new ArrayList<>();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/incoming_requests.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("*****", "onResponse: "+response);

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");

                    if (status.equals("error")) {
                        String message = jsonObject.getString("message");
                        Toast.makeText(RiderIncomingRequestsActivity.this, ""+message, Toast.LENGTH_SHORT).show();
                        return;
                    }

                    JSONArray jsonArray = jsonObject.getJSONArray("requests");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String id = object.getString("id");
                        String seeker_id = object.getString("seeker_id");
                        String ride_id = object.getString("ride_id");
                        String start_point = object.getString("start");
                        String end_point = object.getString("end");
                        String slat = object.getString("slat");
                        String slng = object.getString("slon");
                        String elat = object.getString("elat");
                        String elng = object.getString("elon");
                        String date_time = object.getString("date_time");
                        String statu = object.getString("status");
                        String route = object.getString("polyline");
                        String price = object.getString("price");

                        riderRequests.add(new RiderRequests(id, seeker_id, ride_id, start_point, end_point, slat, slng, elat, elng, date_time, statu, route, price));
                    }

                    RiderRequestsAdapter adapter = new RiderRequestsAdapter(riderRequests, RiderIncomingRequestsActivity.this);
                    incomingRequestRV.setAdapter(adapter);

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(RiderIncomingRequestsActivity.this, ""+error, Toast.LENGTH_SHORT).show();
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("ride_id", ride_id);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);

    }

    private void initViews() {

        incomingRequestRV = findViewById(R.id.incomingRequestRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        incomingRequestRV.setLayoutManager(linearLayoutManager);

    }
}