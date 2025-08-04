package com.allievo.rideshare.adapter;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.R;
import com.allievo.rideshare.RouteActivity;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DriverRequestAdapter extends RecyclerView.Adapter<DriverRequestAdapter.ViewHolder> {

    private static final String TAG = "DriverRequestAdapter";

    private ArrayList<FamilyRides> familyRides;
    private Context context;
    private String ip, uid, type;

    public DriverRequestAdapter(ArrayList<FamilyRides> familyRides, Context context, String type) {
        this.familyRides = familyRides;
        this.context = context;
        this.type = type;
        GlobalPreference preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
        uid = preference.getUID();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_driver_request, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FamilyRides ride = familyRides.get(position);
        holder.textStartPoint.setText(String.format("From : %s", ride.getFrom_location()));
        holder.textEndPoint.setText(String.format("To : %s", ride.getTo_location()));
        holder.textDateTime.setText(String.format("Date & time : %s", ride.getDateTime()));
        holder.textVehicleType.setText(String.format("Vehicle type : %s", ride.getVehicle()));
        holder.textPrice.setText(String.format("Price : %s Rs.", ride.getPrice()));
        if(type.equals("upcoming")){
            holder.btnCancelRide.setVisibility(View.GONE);
            holder.btnAcceptRide.setVisibility(View.GONE);
            holder.btnRouteRide.setVisibility(View.VISIBLE);
            holder.btnContact.setVisibility(View.VISIBLE);
        }else{
            holder.btnCancelRide.setVisibility(View.VISIBLE);
            holder.btnRouteRide.setVisibility(View.VISIBLE);
            holder.btnAcceptRide.setVisibility(View.VISIBLE);
            holder.btnContact.setVisibility(View.GONE);
        }

        holder.btnCancelRide.setOnClickListener(v -> {
            // Handle cancel ride button click
            changeRequestStatus("rejected", ride.getId());

        });
        holder.btnRouteRide.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("slat", ride.getSlat());
            bundle.putString("slon", ride.getSlon());
            bundle.putString("elat", ride.getElat());
            bundle.putString("elon", ride.getElon());

            Intent intent = new Intent(context, RouteActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        });
        holder.btnAcceptRide.setOnClickListener(v -> {
            // Handle accept ride button click
            changeRequestStatus("accepted", ride.getId());
        });
        holder.btnContact.setOnClickListener(v -> {
            // Handle accept ride button click
            getContactDetails(ride.getId());
        });
    }

    private void getContactDetails(String id) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_contact_details.php",
                response -> {
                    Log.d(TAG, "getContactDetails: "+ id + "::" +response);
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");
                        if(status.equals("success")) {
                            JSONObject data = jsonObject.getJSONObject("family_contact");
                            String name = data.getString("name");
                            String phone = data.getString("phone");
                            showCustomDialog(name, phone);
                        }else{
                            Toast.makeText(context, "Please try again", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }, error -> {
            Log.d(TAG, "getContactDetails: "+error);
            Toast.makeText(context, "Please try again", Toast.LENGTH_SHORT).show();

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("ride_id", id);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);

    }

    public void showCustomDialog(String riderName, String riderPhone) {
        // Inflate custom layout
        View dialogView = LayoutInflater.from(context).inflate(R.layout.rider_details_dialog, null);

        // Get references to views
        TextView tvRiderName = dialogView.findViewById(R.id.tvRiderName);
        TextView tvRiderPhone = dialogView.findViewById(R.id.tvRiderPhone);
        Button btnCall = dialogView.findViewById(R.id.btnCall);
        btnCall.setText("Call");

        tvRiderName.setText(riderName);
        tvRiderPhone.setText(riderPhone);
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:"+riderPhone));
            context.startActivity(intent);
        });

        // Create dialog
        final AlertDialog dialog = new AlertDialog.Builder(context)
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

    private void changeRequestStatus(String status, String id) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_request_status.php",
                response -> {
                    Log.d(TAG, "changeRequestStatus: "+response);
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String s = jsonObject.getString("status");
                        String message = jsonObject.getString("message");
                        if(s.equals("success")){
                            Log.d(TAG, "changeRequestStatus: Success");
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
                        }else{
                            Log.d(TAG, "changeRequestStatus: Failed");
                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }, error -> {
                    Log.d(TAG, "changeRequestStatus: Error" + error);
            Toast.makeText(context, "Please try again", Toast.LENGTH_SHORT).show();

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("status", status);
                params.put("ride_id", id);
                params.put("driver_id", uid);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);
    }

    @Override
    public int getItemCount() {
        return familyRides.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView textStartPoint, textEndPoint, textDateTime, textVehicleType, textPrice;
        Button btnCancelRide, btnRouteRide, btnAcceptRide, btnContact;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            textVehicleType = itemView.findViewById(R.id.textVehicleType);
            textPrice = itemView.findViewById(R.id.textPrice);
            btnCancelRide = itemView.findViewById(R.id.btnCancelRide);
            btnRouteRide = itemView.findViewById(R.id.btnRouteRide);
            btnAcceptRide = itemView.findViewById(R.id.btnAcceptRide);
            btnContact = itemView.findViewById(R.id.btnContact);
        }
    }
}
