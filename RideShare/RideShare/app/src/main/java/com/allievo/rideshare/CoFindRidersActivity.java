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

import com.allievo.rideshare.ModelClass.NearByDrivers;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.FamilyNearbyDriversAdapter;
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

public class CoFindRidersActivity extends AppCompatActivity {

    private static final String TAG = "CoFindRidersActivity";
    private RecyclerView rvNearByDrivers;
    private ArrayList<NearByDrivers> nearByDrivers = new ArrayList<>();
    private String ip, uid;
    private String ride_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_co_find_riders);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        ride_id = getIntent().getStringExtra("ride_id");

        initViews();

        findNearByDrivers();

    }

    private void findNearByDrivers() {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_find_drivers.php", response -> {
            Log.d(TAG, "findNearByDrivers: "+response);
            nearByDrivers = new ArrayList<>();

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray object = jsonObject.getJSONArray("drivers");
                    for (int i = 0; i < object.length(); i++) {
                        JSONObject driver = object.getJSONObject(i);
                        String id = driver.getString("id");
                        String name = driver.getString("name");
                        String location = driver.getString("location");
                        String distance = driver.getString("distance");
                        String phone = driver.getString("phone");

                        nearByDrivers.add(new NearByDrivers(id, name, location, distance, phone));
                    }

                    rvNearByDrivers.setAdapter(new FamilyNearbyDriversAdapter(nearByDrivers, ride_id,this));

                }else {
                    Log.d(TAG, "findNearByDrivers: Something went wrong");
                    Toast.makeText(CoFindRidersActivity.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Toast.makeText(CoFindRidersActivity.this, "Something went wrong", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "findNearByDrivers: "+error);
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("ride_id", ride_id);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(CoFindRidersActivity.this);
        queue.add(request);

    }

    private void initViews() {

        rvNearByDrivers = findViewById(R.id.rvNearByDrivers);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        rvNearByDrivers.setLayoutManager(layoutManager);


    }
}