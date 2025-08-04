package com.allievo.rideshare;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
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

public class SeekerLoginActivity extends AppCompatActivity {

    private EditText loginPhoneET, loginPasswordET;
    private String ip;
    private GlobalPreference preference;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seeker_login);

        initViews();

        preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
    }


    public void registerUser(View view) {
        startActivity(new Intent(this, SeekerSignupActivity.class));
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

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/seeker_login.php", s -> {

            String result = s.trim();
            Log.d("******", "onResponse: "+result);
            try {
                JSONObject jsonObject = new JSONObject(result);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray jsonArray = jsonObject.getJSONArray("seeker");
                    String id = jsonArray.getJSONObject(0).getString("id");
                    String name = jsonArray.getJSONObject(0).getString("name");

                    preference.setUID(id);
                    preference.setName(name);

                    startActivity(new Intent(SeekerLoginActivity.this, SeekerHomeActivity.class));

                }else {
                    String message = jsonObject.getString("message");

                    Toast.makeText(SeekerLoginActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, volleyError -> Log.d("******", "onErrorResponse: "+volleyError)){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("password", password);
                params.put("email", phone);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(SeekerLoginActivity.this);
        queue.add(request);

    }

    private void initViews() {
        loginPhoneET = findViewById(R.id.uloginPhoneEditText);
        loginPasswordET = findViewById(R.id.uloginPasswordEditText);
    }

}