package com.allievo.rideshare;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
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

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class SeekerHomeActivity extends AppCompatActivity {

    private TextView fromLocationTV, toLocationTV, dateTimeTV;
    private Button searchBT;
    private CardView myRideRequestCV, myUpcomingRidesCV, myPastRideCV, myProfileCV, feedbackCV, complaintsCV;
    private String ip;
    private String routerpolyline, slat, slon, elat, elon, distance;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seeker_home);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();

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
                            distance = data.getStringExtra("totalDistance");
                            fromLocationTV.setText(from_location);
                            toLocationTV.setText(to_location);
                            Toast.makeText(SeekerHomeActivity.this, "Result: " + from_location + " " + to_location, Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        fromLocationTV.setOnClickListener(v -> {
            Intent intent = new Intent(SeekerHomeActivity.this, MainActivity.class);
            launcher.launch(intent);
        });

        toLocationTV.setOnClickListener(v -> {
            Intent intent = new Intent(SeekerHomeActivity.this, MainActivity.class);
            launcher.launch(intent);
        });

        dateTimeTV.setOnClickListener(v -> {
            showDateTimePicker();
        });

        searchBT.setOnClickListener(v -> {
            if(fromLocationTV.getText().toString().isEmpty() || toLocationTV.getText().toString().isEmpty() || dateTimeTV.getText().toString().isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            searchRides();
        });

        myRideRequestCV.setOnClickListener(v -> {
            Intent intent = new Intent(SeekerHomeActivity.this, SeekerRequestActivity.class);
            startActivity(intent);
        });

        myUpcomingRidesCV.setOnClickListener(v -> {
            Intent intent = new Intent(SeekerHomeActivity.this, SeekerUpcomingRidesActivity.class);
            startActivity(intent);
        });

        myPastRideCV.setOnClickListener(v -> {
            Intent intent = new Intent(SeekerHomeActivity.this, SeekerPastRidesActivity.class);
            startActivity(intent);
        });

        myProfileCV.setOnClickListener(v ->{
            Intent intent = new Intent(SeekerHomeActivity.this, SeekerProfileActivity.class);
            startActivity(intent);
        });

        feedbackCV.setOnClickListener(v ->{
            Intent intent = new Intent(SeekerHomeActivity.this, FeedbackActivity.class);
            intent.putExtra("user_type", "seeker");
            startActivity(intent);
        });

        complaintsCV.setOnClickListener(v ->{
            Intent intent = new Intent(SeekerHomeActivity.this, ComplaintsActivity.class);
            intent.putExtra("user_type", "seeker");
            startActivity(intent);
        });

    }

    private void searchRides() {

        Log.d("routerpolyline", "searchRides: "+routerpolyline);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/near_routes.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("****", "onResponse: "+response);

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    if(status.equals("success")){
                        Intent intent = new Intent(SeekerHomeActivity.this, SearchResultActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putString("response", response);
                        bundle.putString("slat", slat);
                        bundle.putString("slon", slon);
                        bundle.putString("elat", elat);
                        bundle.putString("elon", elon);
                        bundle.putString("routerpolyline", routerpolyline);
                        bundle.putString("from_location", fromLocationTV.getText().toString());
                        bundle.putString("to_location", toLocationTV.getText().toString());
                        bundle.putString("distance", distance);
                        intent.putExtras(bundle);
                        startActivity(intent);
                    }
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
                params.put("route", routerpolyline);
                params.put("date_time", dateTimeTV.getText().toString());
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(stringRequest);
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
                    dateTimeTV.setText(sdf.format(calendar.getTime()));
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
        );
        timePickerDialog.show();
    }

    private void initViews() {
        fromLocationTV = findViewById(R.id.fromLocationTextView);
        toLocationTV = findViewById(R.id.toLocationTextView);
        dateTimeTV = findViewById(R.id.dateTimeTextView);
        searchBT = findViewById(R.id.searchButton);
        myRideRequestCV = findViewById(R.id.myRideRequestCV);
        myUpcomingRidesCV = findViewById(R.id.myUpcomingRidesCV);
        myPastRideCV = findViewById(R.id.myPastRideCV);
        myProfileCV = findViewById(R.id.myProfileCV);
        feedbackCV = findViewById(R.id.feedbackCV);
        complaintsCV = findViewById(R.id.complaintsCV);
    }
}