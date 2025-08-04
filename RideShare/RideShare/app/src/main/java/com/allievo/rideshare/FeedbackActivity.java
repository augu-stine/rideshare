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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class FeedbackActivity extends AppCompatActivity {

    private String ip, uid;
    private String user_type;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        user_type = getIntent().getExtras().getString("user_type");

        EditText feedbackET = findViewById(R.id.feedbackEditText);
        Button sendFeedbackButton = findViewById(R.id.feedbackButton);


        sendFeedbackButton.setOnClickListener(v -> {
            String feedback = feedbackET.getText().toString();
            submitFeedback(feedback, user_type);
        });

    }

    private void submitFeedback(String feedback, String userType) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/add_feedback.php", s -> {
            Log.d("******", "onResponse: "+s.trim());
            String result = s.trim();
            try {
                JSONObject jsonObject = new JSONObject(result);
                String status = jsonObject.getString("status");
                String message = jsonObject.getString("message");

                if(status.equals("success")){
                    finish();
                }

                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, error -> {
            Log.d("******", "onResponse: "+error);
            Toast.makeText(this, "Server busy try again later!", Toast.LENGTH_SHORT).show();

        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("feedback", feedback);
                params.put("user_type", userType);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(request);

    }

}