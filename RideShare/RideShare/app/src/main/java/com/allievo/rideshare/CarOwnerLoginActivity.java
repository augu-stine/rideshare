package com.allievo.rideshare;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class CarOwnerLoginActivity extends AppCompatActivity {

    private EditText loginPhoneET, loginPasswordET;
    private LinearLayout riderSignupLL;
    private String ip;
    private GlobalPreference preference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_car_owner_login);

        initViews();

        preference = new GlobalPreference(this);
        ip = preference.RetriveIP();

        riderSignupLL.setOnClickListener(v -> {
            startActivity(new Intent(CarOwnerLoginActivity.this, CoSignupActivity.class));
        });
    }

    public void forgotPassword(View view) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:admin@rideshare.com")); // only email apps should handle this
        String[] addresses = {"admin@rideshare.com"};
        intent.putExtra(Intent.EXTRA_EMAIL, addresses);
        intent.putExtra(Intent.EXTRA_SUBJECT, "Forgot Password");
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }



    public void userLogin(View view) {

        String phone = loginPhoneET.getText().toString();
        String password = loginPasswordET.getText().toString();

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_login.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {

                String result = s.trim();
                Log.d("******", "onResponse: "+result);
                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String status = jsonObject.getString("status");
                    if(status.equals("success")){
                        JSONArray jsonArray = jsonObject.getJSONArray("family");
                        String id = jsonArray.getJSONObject(0).getString("id");
                        String name = jsonArray.getJSONObject(0).getString("name");

                        preference.setUID(id);
                        preference.setName(name);

                        startActivity(new Intent(CarOwnerLoginActivity.this, CarOwnerHomeActivity.class));

                    }else {
                        String message = jsonObject.getString("message");

                        Toast.makeText(CarOwnerLoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Log.d("******", "onErrorResponse: "+volleyError);
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("password", password);
                params.put("email", phone);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(CarOwnerLoginActivity.this);
        queue.add(request);

    }

    private void initViews() {
        loginPhoneET = findViewById(R.id.uloginPhoneEditText);
        loginPasswordET = findViewById(R.id.uloginPasswordEditText);
        riderSignupLL = findViewById(R.id.riderSignupLL);
    }
}