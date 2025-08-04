package com.allievo.rideshare.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.R;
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

public class DriverNearbyRidesAdapter extends RecyclerView.Adapter<DriverNearbyRidesAdapter.ViewHolder> {

    private static final String TAG = "DriverNearbyRidesAdapte";
    private ArrayList<FamilyRides> familyRidesArrayList;
    private Context context;
    private String ip, uid;

    public DriverNearbyRidesAdapter(ArrayList<FamilyRides> familyRidesArrayList, Context context) {
        this.familyRidesArrayList = familyRidesArrayList;
        this.context = context;
        GlobalPreference preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
        uid = preference.getUID();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_driver_find_rides, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FamilyRides ride = familyRidesArrayList.get(position);
        holder.textStartPoint.setText(String.format("From : %s", ride.getFrom_location()));
        holder.textEndPoint.setText(String.format("To : %s", ride.getTo_location()));
        holder.textDateTime.setText(String.format("Date & time : %s", ride.getDateTime()));
        holder.textVehicleType.setText(String.format("Vehicle type : %s", ride.getVehicle()));

        holder.btnAcceptRide.setOnClickListener(v -> {
            // Handle accept ride button click
            requestRide(ride.getId());
        });
    }

    private void requestRide(String drive_id) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/driver_request_ride.php",
                response -> {
                    Log.d(TAG, "requestRide: "+response);
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");
                        if(status.equals("success")){
                            String message = jsonObject.getString("message");
                            Log.d(TAG, "requestRide: "+message);
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
                        }else{
                            String message = jsonObject.getString("message");
                            Log.d(TAG, "requestRide: "+message);
                            Toast.makeText(context, "Please try Again!", Toast.LENGTH_SHORT).show();

                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }, error -> {
            Log.d(TAG, "requestRide: "+error);

        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("drive_id", drive_id);
                params.put("uid", uid);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(request);

    }

    @Override
    public int getItemCount() {
        return familyRidesArrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView textStartPoint, textEndPoint, textDateTime, textVehicleType;
        Button btnAcceptRide;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            textVehicleType = itemView.findViewById(R.id.textVehicleType);
            btnAcceptRide = itemView.findViewById(R.id.btnAcceptRide);
        }
    }
}
