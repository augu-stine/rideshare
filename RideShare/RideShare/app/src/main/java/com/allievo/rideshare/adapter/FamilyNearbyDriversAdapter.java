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
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.NearByDrivers;
import com.allievo.rideshare.R;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FamilyNearbyDriversAdapter extends RecyclerView.Adapter<FamilyNearbyDriversAdapter.ViewHolder> {

    private static final String TAG = "FamilyNearbyDriversAdap";

    ArrayList<NearByDrivers> nearByDrivers;
    Context context;
    String ip, uid, drive_id;

    public FamilyNearbyDriversAdapter(ArrayList<NearByDrivers> nearByDrivers, String drive_id, Context context) {
        this.nearByDrivers = nearByDrivers;
        this.context = context;
        GlobalPreference preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
        uid = preference.getUID();
        this.drive_id = drive_id;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_driver_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NearByDrivers driver = nearByDrivers.get(position);
        holder.tvDriverName.setText(driver.getName());
        float distance = Float.parseFloat(driver.getDistance());
        float roundedDistance = Math.round(distance * 10f) / 10f;
        holder.tvDistance.setText(String.format("%s km away", roundedDistance));
        holder.tvCity.setText(driver.getLocation());
        holder.btSendRequest.setOnClickListener(v -> {
            sendRequest(driver.getId(), drive_id);
        });
    }

    @Override
    public int getItemCount() {
        return nearByDrivers.size();
    }


    private void sendRequest(String id, String driveId) {

        StringRequest request = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/family_send_request.php", response -> {

            Log.d(TAG, "sendRequest: "+response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String status = jsonObject.getString("status");
                String message = jsonObject.getString("message");
                if(status.equals("success")){
                    Log.d(TAG, "sendRequest: Request sent successfully");
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
                }else{
                    Log.d(TAG, "sendRequest: "+ message);
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
                }

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Log.d(TAG, "sendRequest: "+error);
            Toast.makeText(context, "Please try again", Toast.LENGTH_SHORT).show();
        }){
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("driver_id", id);
                params.put("drive_id", driveId);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvDriverName, tvDistance, tvCity;
        Button btSendRequest;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDriverName = itemView.findViewById(R.id.tvDriverName);
            tvDistance = itemView.findViewById(R.id.tvDistance);
            tvCity = itemView.findViewById(R.id.tvCity);
            btSendRequest = itemView.findViewById(R.id.btSendRequest);
        }
    }
}
