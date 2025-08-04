package com.allievo.rideshare;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class RiderProfileActivity extends AppCompatActivity {

    private static final String TAG = "RiderProfileActivity";

    EditText etPassword;
    TextView textName, textEmail, textPhone, textLicense, textAadhaar;
    Button btChangePassword;
    String ip, uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rider_profile);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        initViews();

        loadDetails();

        btChangePassword.setOnClickListener(v -> {
            changePassword();
        });

        textLicense.setOnClickListener(v -> {

            String url = "http://"+ ip +"/rideshare/backend/media/" + textLicense.getText().toString();

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            intent.setPackage("com.android.chrome");

            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                intent.setPackage(null);
                startActivity(intent);
            }

        });

        textAadhaar.setOnClickListener(v -> {

            String url = "http://"+ ip +"/rideshare/backend/media/" + textAadhaar.getText().toString();

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            intent.setPackage("com.android.chrome");

            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                intent.setPackage(null);
                startActivity(intent);
            }

        });

    }

    private void changePassword() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://" + ip + "/rideshare/rider_change_password.php", response -> {
            Log.d(TAG, "loadDetails: " + response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                String message = jsonObject.getString("message");
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, error -> {
            Log.d(TAG, "loadDetails: " + error);
            Toast.makeText(this, "Please Try Again", Toast.LENGTH_SHORT).show();
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("password", etPassword.getText().toString());
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }

    private void loadDetails() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://" + ip + "/rideshare/rider_profile.php", response -> {
            Log.d(TAG, "loadDetails: " + response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                if (status.equals("success")) {
                    JSONArray jsonArray = jsonObject.getJSONArray("rider");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);

                        textName.setText(object.getString("name"));
                        textEmail.setText(object.getString("email"));
                        textLicense.setText(object.getString("license"));
                        textAadhaar.setText(object.getString("aadhaar"));
                        textPhone.setText(object.getString("phone_number"));
                        etPassword.setText(object.getString("password"));
                    }
                }else{
                    String message = jsonObject.getString("message");
                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, error -> {
            Log.d(TAG, "loadDetails: " + error);
            Toast.makeText(this, "Please Try Again", Toast.LENGTH_SHORT).show();
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    private void initViews() {

        etPassword = findViewById(R.id.etPassword);
        textName = findViewById(R.id.textName);
        textEmail = findViewById(R.id.textEmail);
        textPhone = findViewById(R.id.textPhone);
        textLicense = findViewById(R.id.textLicense);
        textAadhaar = findViewById(R.id.textAadhaar);
        btChangePassword = findViewById(R.id.btChangePassword);

    }
}