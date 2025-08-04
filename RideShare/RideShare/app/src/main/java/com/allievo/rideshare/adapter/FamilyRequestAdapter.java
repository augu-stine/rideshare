package com.allievo.rideshare.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.NearByDrivers;
import com.allievo.rideshare.R;

import java.util.ArrayList;

public class FamilyRequestAdapter extends RecyclerView.Adapter<FamilyRequestAdapter.ViewHolder> {

    private ArrayList<NearByDrivers> drivers;
    private Context context;

    public FamilyRequestAdapter(ArrayList<NearByDrivers> drivers, Context context) {
        this.drivers = drivers;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_requested_driver_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NearByDrivers driver = drivers.get(position);
        holder.tvDriverName.setText(String.format("Name : %s", driver.getName()));
        float distance = Float.parseFloat(driver.getDistance());
        float roundedDistance = Math.round(distance * 10f) / 10f;
        holder.tvDistance.setText(String.format("%s km away", roundedDistance));
        holder.tvCity.setText(String.format("location : %s", driver.getLocation()));
        if(driver.getStatus().equals("requested")){
            holder.tvStatus.setTextColor(Color.parseColor("#FF8800FF"));
        }else if(driver.getStatus().equals("accepted")){
            holder.tvStatus.setTextColor(Color.parseColor("#4CAF50"));
        }else {
            holder.tvStatus.setTextColor(Color.parseColor("#F44336"));
        }

        holder.tvStatus.setText(String.format("Status : %s", driver.getStatus()));

        holder.callBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:"+driver.getPhone()));
                context.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return drivers.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvDriverName, tvDistance, tvCity, tvStatus;
        Button callBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDriverName = itemView.findViewById(R.id.tvDriverName);
            tvDistance = itemView.findViewById(R.id.tvDistance);
            tvCity = itemView.findViewById(R.id.tvCity);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            callBtn = itemView.findViewById(R.id.callBtn);
        }
    }
}
