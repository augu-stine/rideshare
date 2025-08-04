package com.allievo.rideshare;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.MyVehicles;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.MyVehiclesAdapter;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CarOwnerMyVehiclesActivity extends AppCompatActivity {

    private static final String TAG = "CarOwnerMyVehicles";

    private RecyclerView myVehiclesRV;
    private FloatingActionButton addVehicleFab;
    String ip, uid;
    private AlertDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_owner_my_vehicles);

        GlobalPreference preference = new GlobalPreference(this);
        ip =  preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        addVehicleFab.setOnClickListener(v -> {
            showCustomDialog();
        });

        loadMyVehicles();


    }

    private void loadMyVehicles() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST,"http://" + ip + "/rideshare/get_my_vehicles.php", response -> {

            ArrayList<MyVehicles> myVehiclesArrayList = new ArrayList<>();

            Log.d(TAG, "loadMyVehicles: "+response);

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray jsonArray = jsonObject.getJSONArray("vehicles");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject vehicleObject = jsonArray.getJSONObject(i);
                        String id = vehicleObject.getString("id");
                        String modelName = vehicleObject.getString("model_name");
                        String make = vehicleObject.getString("make");
                        String vehicleType = vehicleObject.getString("type");
                        String gas = vehicleObject.getString("gas");

                        myVehiclesArrayList.add(new MyVehicles(id, modelName, make, vehicleType, gas));
                    }

                    MyVehiclesAdapter myVehiclesAdapter = new MyVehiclesAdapter(myVehiclesArrayList, this);
                    myVehiclesRV.setAdapter(myVehiclesAdapter);

                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Log.d(TAG, "loadMyVehicles: "+error);
            Toast.makeText(this, "Please try Again! Server Busy", Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    public void showCustomDialog() {
        // Inflate custom layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.raw_add_vehicle_dialog, null);

        // Get references to views
        EditText etModelName = dialogView.findViewById(R.id.editTextModelName);
        EditText etMake = dialogView.findViewById(R.id.editTextMake);
        EditText etVehicleType = dialogView.findViewById(R.id.editTextVehicleType);
        EditText etGas = dialogView.findViewById(R.id.editTextGas);
        Button btnAdd = dialogView.findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> {
            addVehicle(etModelName.getText().toString(), etMake.getText().toString(), etVehicleType.getText().toString(), etGas.getText().toString());
        });

        // Create dialog
        dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(true)
                .create();

        // Customize dialog window
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            window.setGravity(Gravity.CENTER);
        }

        dialog.show();
    }

    private void addVehicle(String modelName, String make, String vehicleType, String gas) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST,"http://" + ip + "/rideshare/addVehicle.php", response -> {
            Log.d(TAG, "addVehicle: "+response);

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                String message = jsonObject.getString("message");
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

                dialog.dismiss();

                loadMyVehicles();

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Log.d(TAG, "addVehicle: "+error);
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("modelName", modelName);
                params.put("make", make);
                params.put("vehicleType", vehicleType);
                params.put("gas", gas);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }


    private void initViews() {

        myVehiclesRV = findViewById(R.id.myVehiclesRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        myVehiclesRV.setLayoutManager(linearLayoutManager);

        addVehicleFab = findViewById(R.id.addVehicleFab);

    }
}