package com.allievo.rideshare.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.SeekerRequest;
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

public class SeekerRequestAdapter extends RecyclerView.Adapter<SeekerRequestAdapter.ViewHolder> {

    private Context context;
    private ArrayList<SeekerRequest> seekerRequestArrayList;
    String ip, uid;

    public SeekerRequestAdapter(Context context, ArrayList<SeekerRequest> seekerRequestArrayList) {
        this.context = context;
        this.seekerRequestArrayList = seekerRequestArrayList;
        GlobalPreference preference = new GlobalPreference(context);
        ip = preference.RetriveIP();
        uid = preference.getUID();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_seeker_requests, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SeekerRequest seekerRequest = seekerRequestArrayList.get(position);
        holder.textStartPoint.setText(String.format("From : %s", seekerRequest.getStart_location()));
        holder.textEndPoint.setText(String.format("To : %s", seekerRequest.getEnd_location()));
        holder.textDateTime.setText(String.format("Date & time : %s", seekerRequest.getDate_time()));
        holder.textRideStatus.setText(String.format("Status : %s", seekerRequest.getStatus()));
        holder.textPrice.setText(String.format("Price : %s", seekerRequest.getPrice()));
        holder.btnCancelRequest.setOnClickListener(v -> {

        });

        holder.btnPay.setOnClickListener(v -> {
            pay(seekerRequest.getId());
        });

        if(seekerRequest.getStatus().equals("accepted")){
            holder.btnPay.setText("Pay "+seekerRequest.getPrice());
            holder.textRideStatus.setTextColor(context.getColor(R.color.green));
            holder.btnPay.setVisibility(View.VISIBLE);
        }else if(seekerRequest.getStatus().equals("rejected")){
            holder.btnPay.setVisibility(View.GONE);
            holder.btnCancelRequest.setVisibility(View.GONE);
            holder.textRideStatus.setTextColor(context.getColor(R.color.red));
        }else if(seekerRequest.getStatus().equals("pending")){
            holder.btnPay.setVisibility(View.GONE);
            holder.textRideStatus.setTextColor(context.getColor(R.color.orange));
        }else if(seekerRequest.getStatus().equals("confirmed")){
            holder.btnPay.setVisibility(View.GONE);
            holder.btnCancelRequest.setVisibility(View.GONE);
            holder.textRideStatus.setTextColor(context.getColor(R.color.green));
        }

    }

    private void pay(String id) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ip+"/rideshare/seeker_pay_ride.php", response ->  {
            Toast.makeText(context, ""+response, Toast.LENGTH_SHORT).show();
        }, error -> {
            Toast.makeText(context, ""+error, Toast.LENGTH_SHORT).show();
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("ride_id", id);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(stringRequest);

    }

    @Override
    public int getItemCount() {
        return seekerRequestArrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView textStartPoint, textEndPoint, textDateTime, textRideStatus, textPrice;
        Button btnCancelRequest, btnPay;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textStartPoint = itemView.findViewById(R.id.textStartLocation);
            textEndPoint = itemView.findViewById(R.id.textEndLocation);
            textDateTime = itemView.findViewById(R.id.textRideDateTime);
            textRideStatus = itemView.findViewById(R.id.textRideStatus);
            textPrice = itemView.findViewById(R.id.textPrice);
            btnCancelRequest = itemView.findViewById(R.id.btnCancelRequest);
            btnPay = itemView.findViewById(R.id.btnPay);
        }
    }
}
