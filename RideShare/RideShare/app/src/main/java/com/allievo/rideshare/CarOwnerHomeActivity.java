package com.allievo.rideshare;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.allievo.rideshare.ModelClass.MyVehicles;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.MyVehiclesAdapter;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CarOwnerHomeActivity extends AppCompatActivity {

    private static final String TAG = "CarOwnerHomeActivity";

    private TextView fromLocationTV, toLocationTV, dateTV;
    private EditText priceET;
    private Button submitButton;
    private Spinner vehicleSpinner;
    private CardView upcomingRidesCV, pastRidesCV, myVehiclesCV, myProfileCV, feedbackCV, complaintsCV;
    private Calendar calendar;
    private String slat, slon, elat, elon;
    private String ip, uid;
    private String routerpolyline;
    private String rid;
    private String selectedType = "0";
    private List<String> myVehiclesList = new ArrayList<>();
    private HashMap<String, String> vehicles = new HashMap<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_owner_home);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        calendar = Calendar.getInstance();

        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String from_location = data.getStringExtra("from_location");
                            String to_location = data.getStringExtra("to_location");
                            slat = data.getStringExtra("slat");
                            slon = data.getStringExtra("slon");
                            elat = data.getStringExtra("elat");
                            elon = data.getStringExtra("elon");
                            routerpolyline = data.getStringExtra("routerpolyline");
                            fromLocationTV.setText(from_location);
                            toLocationTV.setText(to_location);
                        }
                    }
                }
        );

        fromLocationTV.setOnClickListener(v -> {
            Intent intent = new Intent(CarOwnerHomeActivity.this, MainActivity.class);
            launcher.launch(intent);
        });

        dateTV.setOnClickListener(v -> {
            showDateTimePicker();
        });

        submitButton.setOnClickListener(v -> {
            String fromLocation = fromLocationTV.getText().toString();
            String toLocation = toLocationTV.getText().toString();
            String dateTime = dateTV.getText().toString();
            String price = priceET.getText().toString();
            if (fromLocation.isEmpty() || toLocation.isEmpty() || dateTime.isEmpty() || selectedType.isEmpty() || price.isEmpty()) {
                Toast.makeText(CarOwnerHomeActivity.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }
            else {
                postRide(fromLocation, toLocation, dateTime, price);
            }
        });

        upcomingRidesCV.setOnClickListener(View -> {
            Intent intent = new Intent(CarOwnerHomeActivity.this, CarOwnerUpcomingRidersActivity.class);
            startActivity(intent);
        });

        pastRidesCV.setOnClickListener(View -> {
            Intent intent = new Intent(CarOwnerHomeActivity.this, CarOwnerPastRidesActivity.class);
            startActivity(intent);
        });

        myVehiclesCV.setOnClickListener(View -> {
            Intent intent = new Intent(CarOwnerHomeActivity.this, CarOwnerMyVehiclesActivity.class);
            startActivity(intent);
        });

        myProfileCV.setOnClickListener(View -> {
            Intent intent = new Intent(CarOwnerHomeActivity.this, CarOwnerProfileActivity.class);
            startActivity(intent);
        });

        feedbackCV.setOnClickListener(v ->{
            Intent intent = new Intent(CarOwnerHomeActivity.this, FeedbackActivity.class);
            intent.putExtra("user_type", "family");
            startActivity(intent);
        });

        complaintsCV.setOnClickListener(v ->{
            Intent intent = new Intent(CarOwnerHomeActivity.this, ComplaintsActivity.class);
            intent.putExtra("user_type", "family");
            startActivity(intent);
        });

        loadMyVehicles();

    }

    private void postRide(String fromLocation, String toLocation, String dateTime, String price) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/add_family_ride.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("909090", "onResponse: "+response);

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    if(status.equals("success")){
                        Toast.makeText(CarOwnerHomeActivity.this, "Ride Added Successfully", Toast.LENGTH_SHORT).show();
                        fromLocationTV.setText("");
                        toLocationTV.setText("");
                        dateTV.setText("");
                    }else{
                        Toast.makeText(CarOwnerHomeActivity.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d(TAG, "onErrorResponse: "+error);
                Toast.makeText(CarOwnerHomeActivity.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("route", routerpolyline);
                params.put("vehicle", selectedType);
                params.put("from_location", fromLocation);
                params.put("to_location", toLocation);
                params.put("slat", slat);
                params.put("slon", slon);
                params.put("elat", elat);
                params.put("elon", elon);
                params.put("dateTime", dateTime);
                params.put("price", price);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);
        
    }

    private void loadMyVehicles() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST,"http://" + ip + "/rideshare/get_my_vehicles.php", response -> {

            Log.d(TAG, "loadMyVehicles: "+response);
            myVehiclesList = new ArrayList<>();

            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if(status.equals("success")){

                    myVehiclesList.add("---Select Vehicle---");

                    JSONArray jsonArray = jsonObject.getJSONArray("vehicles");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject vehicleObject = jsonArray.getJSONObject(i);

                        String id = vehicleObject.getString("id");
                        String modelName = vehicleObject.getString("model_name");
                        vehicles.put(modelName, id);
                        myVehiclesList.add(modelName);
                    }
                }else{
                    myVehiclesList.add("---No Vehicles Found---");
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        myVehiclesList
                );
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                vehicleSpinner.setAdapter(adapter);

                vehicleSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        if (position > 0) { // Skip the hint item
                            selectedType = vehicles.get(parent.getItemAtPosition(position).toString());

                            Toast.makeText(CarOwnerHomeActivity.this, ""+selectedType, Toast.LENGTH_SHORT).show();
                        }else{
                            selectedType = "";
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        // Do nothing
                        selectedType = "";
                    }
                });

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
    
    private void showDateTimePicker() {
        // First show DatePicker
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    // After selecting date, show TimePicker
                    showTimePicker();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void showTimePicker() {
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);

                    // Display the full DateTime
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                    dateTV.setText(sdf.format(calendar.getTime()));
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
        );
        timePickerDialog.show();
    }

    private void initViews() {
        fromLocationTV = findViewById(R.id.fromLocationEditText);
        toLocationTV = findViewById(R.id.toLocationEditText);
        dateTV = findViewById(R.id.dateTimeTextView);
        priceET = findViewById(R.id.priceEditText);
        vehicleSpinner = findViewById(R.id.vehicleSpinner);
        submitButton = findViewById(R.id.submitButton);
        upcomingRidesCV = findViewById(R.id.upcomingRidesCardView);
        pastRidesCV = findViewById(R.id.pastRidesCardView);
        myVehiclesCV = findViewById(R.id.myVehiclesCardView);
        myProfileCV = findViewById(R.id.myProfileCardView);
        feedbackCV = findViewById(R.id.feedbackCV);
        complaintsCV = findViewById(R.id.complaintsCV);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                myVehiclesList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        vehicleSpinner.setAdapter(adapter);

        vehicleSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Skip the hint item
                    selectedType = vehicles.get(parent.getItemAtPosition(position).toString());
                    Toast.makeText(CarOwnerHomeActivity.this,
                            "Selected: " + selectedType,
                            Toast.LENGTH_SHORT).show();
                }else{
                    selectedType = "";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
                selectedType = "";
            }
        });

    }

    @Override
    protected void onPostResume() {
        super.onPostResume();
        loadMyVehicles();
    }
    
}