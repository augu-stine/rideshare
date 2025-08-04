package com.allievo.rideshare;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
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
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class RiderHomeActivity extends AppCompatActivity {

    TextView fromLocationTV, toLocationTV, dateTV, seatsET;
    Button submitButton;
    Spinner vehicleTypeSpinner;
    CardView upcomingRidesCV, pastRidesCV, ridesProfileCV, feedbackCV, complaintsCV;
    private Calendar calendar;
    private String slat, slon, elat, elon;
    private String ip;
    private String routerpolyline;
    private String rid;
    private String selectedType = "";
    private String distance;

    @RequiresApi(api = Build.VERSION_CODES.R)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View decorView = getWindow().getDecorView();
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(getWindow(), decorView);
        controller.show(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.navigationBars());
        getWindow().setDecorFitsSystemWindows(true);

        setContentView(R.layout.activity_rider_home);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        rid = preference.getUID();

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
                            distance = data.getStringExtra("totalDistance");
                            routerpolyline = data.getStringExtra("routerpolyline");
                            fromLocationTV.setText(from_location);
                            toLocationTV.setText(to_location);
                            Toast.makeText(RiderHomeActivity.this, "Result: " + distance, Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        fromLocationTV.setOnClickListener(v -> {
            Intent intent = new Intent(RiderHomeActivity.this, MainActivity.class);
            launcher.launch(intent);
        });

        dateTV.setOnClickListener(v -> {
            showDateTimePicker();
        });

        submitButton.setOnClickListener(v -> {
            String fromLocation = fromLocationTV.getText().toString();
            String toLocation = toLocationTV.getText().toString();
            String dateTime = dateTV.getText().toString();
            String seats = seatsET.getText().toString();
            if (fromLocation.isEmpty() || toLocation.isEmpty() || dateTime.isEmpty() || seats.isEmpty() || selectedType.isEmpty()) {
                Toast.makeText(RiderHomeActivity.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }
            else {
                postRider(fromLocation, toLocation, dateTime, seats);
            }
        });

        upcomingRidesCV.setOnClickListener(View -> {
            Intent intent = new Intent(RiderHomeActivity.this, RiderUpcomingRidesActivity.class);
            startActivity(intent);
        });

        pastRidesCV.setOnClickListener(View -> {
            Intent intent = new Intent(RiderHomeActivity.this, RiderPastRidesActivity.class);
            startActivity(intent);
        });

        ridesProfileCV.setOnClickListener(v -> {
            Intent intent = new Intent(RiderHomeActivity.this, RiderProfileActivity.class);
            startActivity(intent);
        });

        feedbackCV.setOnClickListener(v ->{
            Intent intent = new Intent(RiderHomeActivity.this, FeedbackActivity.class);
            intent.putExtra("user_type", "rider");
            startActivity(intent);
        });

        complaintsCV.setOnClickListener(v ->{
            Intent intent = new Intent(RiderHomeActivity.this, ComplaintsActivity.class);
            intent.putExtra("user_type", "rider");
            startActivity(intent);
        });
    }

    private void postRider(String fromLocation, String toLocation, String dateTime, String seats) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/add_route.php", response -> {

            Toast.makeText(RiderHomeActivity.this, ""+response, Toast.LENGTH_SHORT).show();
            Log.d("909090", "onResponse: "+response);

        }, error -> Toast.makeText(RiderHomeActivity.this, ""+error, Toast.LENGTH_SHORT).show()){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("rid", rid);
                params.put("route", routerpolyline);
                params.put("vehicleType", selectedType);
                params.put("from_location", fromLocation);
                params.put("to_location", toLocation);
                params.put("slat", slat);
                params.put("slon", slon);
                params.put("elat", elat);
                params.put("elon", elon);
                params.put("seats", seats);
                params.put("dateTime", dateTime);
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
        seatsET = findViewById(R.id.seatsEditText);
        vehicleTypeSpinner = findViewById(R.id.vehicleTypeSpinner);
        submitButton = findViewById(R.id.submitButton);
        upcomingRidesCV = findViewById(R.id.upcomingRidesCardView);
        pastRidesCV = findViewById(R.id.pastRidesCardView);
        ridesProfileCV = findViewById(R.id.ridesProfileCardView);
        feedbackCV = findViewById(R.id.feedbackCV);
        complaintsCV = findViewById(R.id.complaintsCV);

        List<String> vehicleType = new ArrayList<>();
        vehicleType.add("--- Choose Vehicle Type ---");
        vehicleType.add("Four Wheeler");
        vehicleType.add("Two Wheeler");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                vehicleType
        );
        // Specify the layout to use when the list appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Apply the adapter to the spinner
        vehicleTypeSpinner.setAdapter(adapter);

        vehicleTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Skip the hint item
                    selectedType = parent.getItemAtPosition(position).toString();
                    Toast.makeText(RiderHomeActivity.this,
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

}