package com.allievo.rideshare.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.RiderRequests;
import com.allievo.rideshare.R;
import com.allievo.rideshare.Utils.GlobalPreference;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RiderRequestsAdapter extends RecyclerView.Adapter<RiderRequestsAdapter.ViewHolder> {

    private final String ip;
    private ArrayList<RiderRequests> riderRequests;
    private Context context;

    public RiderRequestsAdapter(ArrayList<RiderRequests> riderRequests, Context context) {
        this.riderRequests = riderRequests;
        this.context = context;
        GlobalPreference preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_incoming_request, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RiderRequests request = riderRequests.get(position);
        holder.textStartPoint.setText(String.format("From : %s", request.getStart_point()));
        holder.textEndPoint.setText(String.format("To : %s", request.getEnd_point()));
        holder.textPrice.setText(String.format("Price : %s.Rs", request.getPrice()));
        holder.btnAcceptRide.setOnClickListener(v -> {
            changeRequestStatus(request.getId(), "accepted");
        });
        holder.btnCancelRide.setOnClickListener(v -> {
            changeRequestStatus(request.getId(), "rejected");
        });

    }

    private void changeRequestStatus(String id, String status) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/request_status_change.php", s ->{
            Toast.makeText(context, ""+s, Toast.LENGTH_SHORT).show();
        }, e -> {
            Toast.makeText(context, ""+e, Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("request_id", id);
                params.put("status", status);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(stringRequest);

    }

    @Override
    public int getItemCount() {
        return riderRequests.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView textStartPoint, textEndPoint, textPrice;
        Button btnCancelRide, btnAcceptRide;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textPrice = itemView.findViewById(R.id.textPrice);
            btnAcceptRide = itemView.findViewById(R.id.btnAcceptRide);
            btnCancelRide = itemView.findViewById(R.id.btnCancelRide);
        }
    }
}
