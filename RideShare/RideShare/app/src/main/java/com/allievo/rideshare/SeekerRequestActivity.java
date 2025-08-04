package com.allievo.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.SeekerRequest;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.SeekerRequestAdapter;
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

public class SeekerRequestActivity extends AppCompatActivity {

    GlobalPreference preference;
    private String ip;
    private String uid;
    private RecyclerView seekerRequestRV;
    private ArrayList<SeekerRequest> seekerRequestArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seeker_request);

        preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadMyRequest();
    }

    private void loadMyRequest() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/seeker_requests.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("****", "onResponse: "+response);
                seekerRequestArrayList  = new ArrayList<>();

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String statuss = jsonObject.getString("status");
                    if (statuss.equals("error")) {
                        String message = jsonObject.getString("message");
                        Toast.makeText(SeekerRequestActivity.this, message, Toast.LENGTH_SHORT).show();
                        return;
                    }

                    JSONArray jsonArray = jsonObject.getJSONArray("requests");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String id = object.getString("id");
                        String ride_id = object.getString("ride_id");
                        String rider_id = object.getString("rider_id");
                        String seeker_id = object.getString("seeker_id");
                        String start_location = object.getString("start");
                        String end_location = object.getString("end");
                        String slat = object.getString("slat");
                        String slon = object.getString("slon");
                        String elat = object.getString("elat");
                        String elon = object.getString("elon");
                        String date_time = object.getString("date_time");
                        String status = object.getString("status");
                        String polyline = object.getString("polyline");
                        String price = object.getString("price");

                        seekerRequestArrayList.add(new SeekerRequest(id, ride_id, rider_id, seeker_id, start_location, end_location, slat, slon, elat, elon, date_time, status, polyline, price));

                    }

                    SeekerRequestAdapter adapter = new SeekerRequestAdapter(SeekerRequestActivity.this, seekerRequestArrayList);
                    seekerRequestRV.setAdapter(adapter);

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }


            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("****", "onErrorResponse: "+error);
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

        seekerRequestRV = findViewById(R.id.seekerRequestRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        seekerRequestRV.setLayoutManager(linearLayoutManager);
    }
}