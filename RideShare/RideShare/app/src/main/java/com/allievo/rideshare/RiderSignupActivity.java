package com.allievo.rideshare;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class RiderSignupActivity extends AppCompatActivity {

    private EditText nameET, emailET, phoneET, passwordET;
    private TextView aadhaarET, licenseET;
    private ConstraintLayout clAadhaar;
    private Button registerButton;
    private String ip;
    private String aadhaar_fileName, aadhaar_base64File;
    private String license_fileName, license_base64File;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rider_signup);

        GlobalPreference preference = new GlobalPreference(this);
        ip = preference.RetriveIP();

        initViews();

        registerButton.setOnClickListener(v -> {
            String name = nameET.getText().toString();
            String email = emailET.getText().toString();
            String phone = phoneET.getText().toString();
            String password = passwordET.getText().toString();
            String driverLicense = licenseET.getText().toString();
            String aadhaar = aadhaarET.getText().toString();

            if( name.isEmpty() || email.isEmpty() || phone.isEmpty() || driverLicense.isEmpty() || aadhaar.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }else if (!isValidPhoneNumber(phone)){
                Toast.makeText(this, "Please enter a valid phone number", Toast.LENGTH_SHORT).show();
            }else if (!isValidEmail(email)){
                Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show();
            }
            else
                register();
        });

        aadhaarET.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("*/*"); // or use "image/*" for images only
            startActivityForResult(intent, 101);
        });

        licenseET.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("*/*"); // or use "image/*" for images only
            startActivityForResult(intent, 102);
        });
    }

    private void register() {

        String name = nameET.getText().toString();
        String email = emailET.getText().toString();
        String phone = phoneET.getText().toString();
        String password = passwordET.getText().toString();

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/rider_register.php", s -> {
            Log.d("******", "onResponse: "+s.trim());
            String result = s.trim();
            try {
                JSONObject jsonObject = new JSONObject(result);
                String status = jsonObject.getString("status");
                String message = jsonObject.getString("message");

                Toast.makeText(RiderSignupActivity.this, message, Toast.LENGTH_SHORT).show();

                if(status.equals("success")){
                    finish();
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, volleyError -> {
            Log.d("******", "onErrorResponse: "+volleyError);
//                Toast.makeText(UserRegisterActivity.this, ""+volleyError, Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("email", email);
                params.put("phone", phone);
                params.put("license_file", license_base64File);
                params.put("license", license_fileName);
                params.put("aadhaar_file", aadhaar_base64File);
                params.put("aadhaar", aadhaar_fileName);
                params.put("password", password);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(RiderSignupActivity.this);
        queue.add(request);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 101 && resultCode == RESULT_OK && data != null) {
            Uri fileUri = data.getData();

            try {
                InputStream inputStream = getContentResolver().openInputStream(fileUri);
                aadhaar_fileName = getFileName(fileUri);
                aadhaarET.setText(aadhaar_fileName);
                byte[] fileBytes = getBytes(inputStream);
                aadhaar_base64File = Base64.encodeToString(fileBytes, Base64.DEFAULT);

//                uploadFileToServer(aadhaar_base64File, aadhaar_fileName); // you can get actual filename using content resolver
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (requestCode == 102 && resultCode == RESULT_OK && data != null) {
            Uri fileUri = data.getData();

            try {
                InputStream inputStream = getContentResolver().openInputStream(fileUri);
                license_fileName = getFileName(fileUri);
                licenseET.setText(license_fileName);
                byte[] fileBytes = getBytes(inputStream);
                license_base64File = Base64.encodeToString(fileBytes, Base64.DEFAULT);

//                uploadFileToServer(license_base64File, aadhaar_fileName); // you can get actual filename using content resolver
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String getFileName(Uri uri) {
        String result = null;

        if (uri.getScheme().equals("content")) {
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndexOrThrow(OpenableColumns.DISPLAY_NAME));
                }
            } finally {
                if (cursor != null) cursor.close();
            }
        }

        if (result == null) {
            result = uri.getPath();
            int cut = result.lastIndexOf('/');
            if (cut != -1) {
                result = result.substring(cut + 1);
            }
        }

        return result;
    }

    public byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
    }

    public void uploadFileToServer(String base64File, String fileName) {
        String url = "http://"+ip+"/rideshare/upload_base64.php";

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("file_data", base64File);
            jsonBody.put("file_name", fileName);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonBody,
                response -> {
                    Log.d("UPLOAD", "Success: " + response.toString());
                },
                error -> {
                    Log.e("UPLOAD", "Error: " + error.toString());
                });

        Volley.newRequestQueue(this).add(request);
    }

    private void initViews() {

        nameET = findViewById(R.id.nameEditText);
        emailET = findViewById(R.id.emailEditText);
        phoneET = findViewById(R.id.phoneEditText);
        licenseET = findViewById(R.id.licenseEditText);
        aadhaarET = findViewById(R.id.aadhaarEditText);
        passwordET = findViewById(R.id.passwordEditText);
        registerButton = findViewById(R.id.registerButton);
        clAadhaar = findViewById(R.id.clAadhaar);
    }

    public boolean isValidPhoneNumber(String number) {
        String phoneNumberPattern = "^(\\+91[-\\s]?)?[6-9]\\d{9}$";
        return number.matches(phoneNumberPattern);
    }

    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        return email.matches(emailPattern);
    }

}