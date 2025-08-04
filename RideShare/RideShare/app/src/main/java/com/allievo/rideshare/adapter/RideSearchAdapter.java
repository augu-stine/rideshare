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

import com.allievo.rideshare.ModelClass.RideSearch;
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

public class RideSearchAdapter extends RecyclerView.Adapter<RideSearchAdapter.MyViewHolder> {

    private static final String TAG = "RideSearchAdapter";
    private final GlobalPreference preference;
    private final String ip, uid;
    private Context context;
    private ArrayList<RideSearch> rideSearchArrayList;
    private String from_location, to_location, slat, slon, elat, elon, routerpolyline, distance, price;

    public RideSearchAdapter(Context context, ArrayList<RideSearch> rideSearchArrayList, String from_location, String to_location, String slat, String slon, String elat, String elon, String routerpolyline, String distance, String price) {
        this.context = context;
        this.rideSearchArrayList = rideSearchArrayList;
        preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
        uid = preference.getUID();
        this.from_location = from_location;
        this.to_location = to_location;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.routerpolyline = routerpolyline;
        this.distance = distance;
        this.price = price;

        Log.d(TAG, "RideSearchAdapter: "+from_location+" "+to_location+" "+slat+" "+slon+" "+elat+" "+elon+" "+routerpolyline);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_search_result, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        RideSearch rideSearch = rideSearchArrayList.get(position);
        holder.textStartPoint.setText(String.format("From : %s", rideSearch.getFrom_loc()));
        holder.textEndPoint.setText(String.format("To : %s", rideSearch.getTo_loc()));
        holder.textDateTime.setText(String.format("Date & time : %s", rideSearch.getDate_time()));
        holder.textSeatsAvailable.setText(String.format("Seats : %s", rideSearch.getSeats()));
        holder.btnRequestRide.setOnClickListener(v -> {
            sendRequest(rideSearch.getId(), rideSearch.getDate_time());
        });
    }

    private void sendRequest(String id, String dateTime) {

//        Toast.makeText(context, ""+dateTime+" "+uid, Toast.LENGTH_SHORT).show();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://" + ip + "/rideshare/request_ride.php", response -> {

            Log.d(TAG, "onResponse: "+response);
            try {
                JSONObject jsonObject = new JSONObject(response);
                String message = jsonObject.getString("message");
                Toast.makeText(context, ""+message, Toast.LENGTH_SHORT).show();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

        }, error -> {
            Toast.makeText(context, ""+error, Toast.LENGTH_SHORT).show();
            Log.d(TAG, "onErrorResponse: "+error);
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("uid", uid);
                params.put("rid", id);
                params.put("from_loc", from_location);
                params.put("to_loc", to_location);
                params.put("slat", slat);
                params.put("slon", slon);
                params.put("elat", elat);
                params.put("elon", elon);
                params.put("polyline", routerpolyline);
                params.put("polyline", routerpolyline);
                params.put("date_time", dateTime);
                params.put("price", price);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(stringRequest);

    }

    @Override
    public int getItemCount() {
        return rideSearchArrayList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView textStartPoint, textEndPoint, textDateTime, textSeatsAvailable;
        Button btnRequestRide;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            textSeatsAvailable = itemView.findViewById(R.id.textSeatsAvailable);
            btnRequestRide = itemView.findViewById(R.id.btnRequestRide);
        }
    }
}
