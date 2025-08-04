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

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.ModelClass.NearByDrivers;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.FamilyRequestAdapter;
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

public class CoMyRequestsActivity extends AppCompatActivity {

    private static final String TAG = "CoMyRequestsActivity";

    private String ride_id, ip, uid;
    private RecyclerView rvMyRequest;
    private ArrayList<NearByDrivers> myRequests = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_co_my_requests);

        ride_id = getIntent().getStringExtra("ride_id");

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadMyRequests();
    }

    private void loadMyRequests() {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_my_requests.php", response -> {
            Log.d(TAG, "loadMyRequests: " + response);
            myRequests = new ArrayList<>();
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray jsonArray = jsonObject.getJSONArray("driver");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject driver = jsonArray.getJSONObject(i);
                        String id = driver.getString("id");
                        String name = driver.getString("name");
                        String location = driver.getString("location");
                        String distance = driver.getString("distance");
                        String phone = driver.getString("phone");
                        String s = driver.getString("status");

                        NearByDrivers nearByDrivers = new NearByDrivers(id, name, location, distance, phone);
                        nearByDrivers.setStatus(s);
                        myRequests.add(nearByDrivers);
                    }

                    rvMyRequest.setAdapter(new FamilyRequestAdapter(myRequests, this));
                }else{
                    Toast.makeText(this, "No requests found", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Toast.makeText(this, ""+error, Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("ride_id", ride_id);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(CoMyRequestsActivity.this);
        queue.add(request);

    }

    private void initViews() {

        rvMyRequest = findViewById(R.id.rvMyRequest);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        rvMyRequest.setLayoutManager(layoutManager);

    }
}