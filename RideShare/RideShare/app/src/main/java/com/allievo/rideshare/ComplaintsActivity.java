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
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.Complaints;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.allievo.rideshare.adapter.MyComplaintsAdapter;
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

public class ComplaintsActivity extends AppCompatActivity {

    private RecyclerView complaintsRV;
    private FloatingActionButton addComplaintsFab;
    private String ip, uid, user_type;
    private AlertDialog dialog;
    private ArrayList<Complaints> complaintsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_complaints);

        initViews();

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();
        uid = preference.getUID();

        user_type = getIntent().getExtras().getString("user_type");

        addComplaintsFab.setOnClickListener(v -> {
            showCustomDialog();
        });

        getMyComplaints();

    }

    private void getMyComplaints() {

        complaintsList = new ArrayList<>();

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/get_complaints.php", s -> {
            String result = s.trim();

            Log.d("*********", "getMyComplaints: "+ result);

            try {
                JSONObject jsonObject = new JSONObject(result);
                String status = jsonObject.getString("status");
                if(status.equals("success")){
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String id = object.getString("id");
                        String uid = object.getString("uid");
                        String user_type = object.getString("user_type");
                        String title = object.getString("title");
                        String message = object.getString("message");
                        String reply = object.getString("reply");

                        complaintsList.add(new Complaints(id, uid, user_type, title, message, reply));
                    }

                    MyComplaintsAdapter adapter = new MyComplaintsAdapter(complaintsList, this);
                    complaintsRV.setAdapter(adapter);
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }


        }, error -> {
            Log.d("*********", "getMyComplaints: "+error);
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("user_type", user_type);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(request);

    }

    public void showCustomDialog() {
        // Inflate custom layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.raw_complaint_dialog, null);

        // Get references to views
        EditText titleET = dialogView.findViewById(R.id.titleEditText);
        EditText messageET = dialogView.findViewById(R.id.messageEditText);
        Button sendComplaintButton = dialogView.findViewById(R.id.sendComplaintButton);

        sendComplaintButton.setOnClickListener(v -> {
            String title = titleET.getText().toString();
            String message = messageET.getText().toString();
            if (title.isEmpty() || message.isEmpty()) {
                if(title.isEmpty())
                    Toast.makeText(this, "Please fill title", Toast.LENGTH_SHORT).show();
                else if (message.isEmpty()) {
                    Toast.makeText(this, "Please fill message", Toast.LENGTH_SHORT).show();
                }
            }
            else
                submitComplaint(title, message);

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

    private void submitComplaint(String title, String message) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/add_complaints.php", s -> {
            Log.d("******", "onResponse: "+s.trim());
            String result = s.trim();
            try {
                JSONObject jsonObject = new JSONObject(result);
                String status = jsonObject.getString("status");
                String msg = jsonObject.getString("message");
                if(status.equals("success")){
                    dialog.dismiss();
                    getMyComplaints();
                }

                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();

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
                params.put("title", title);
                params.put("message", message);
                params.put("user_type", user_type);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(request);

    }

    private void initViews() {

        complaintsRV = findViewById(R.id.complaintsRecyclerView);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        complaintsRV.setLayoutManager(layoutManager);

        addComplaintsFab = findViewById(R.id.addComplaintsFab);

    }
}