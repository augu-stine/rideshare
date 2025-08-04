package com.allievo.rideshare.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.SeekerUpcomingRides;
import com.allievo.rideshare.R;
import com.allievo.rideshare.RouteActivity;

import java.util.ArrayList;

public class SeekerRidesAdapter extends RecyclerView.Adapter<SeekerRidesAdapter.ViewHolder> {

    private ArrayList<SeekerUpcomingRides> seekerUpcomingRides;
    private Context context;

    public SeekerRidesAdapter(ArrayList<SeekerUpcomingRides> seekerUpcomingRides, Context context) {
        this.seekerUpcomingRides = seekerUpcomingRides;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_seeker_rides, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SeekerUpcomingRides ride = seekerUpcomingRides.get(position);
        holder.textStartPoint.setText(String.format("From : %s", ride.getFrom_loc()));
        holder.textEndPoint.setText(String.format("To : %s", ride.getTo_loc()));
        holder.textDateTime.setText(String.format("Date : %s", ride.getDate_time()));
        holder.textPrice.setText(String.format("Price : %s", ride.getPrice()));
        holder.riderDetailsButton.setOnClickListener(v -> {
            showCustomDialog(ride.getRider_name(), ride.getRider_phone());
        });

        holder.routeButton.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("slat", ride.getSlat());
            bundle.putString("slon", ride.getSlon());
            bundle.putString("elat", ride.getElat());
            bundle.putString("elon", ride.getElon());

            Intent intent = new Intent(context, RouteActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return seekerUpcomingRides.size();
    }

    public void showCustomDialog(String riderName, String riderPhone) {
        // Inflate custom layout
        View dialogView = LayoutInflater.from(context).inflate(R.layout.rider_details_dialog, null);

        // Get references to views
        TextView tvRiderName = dialogView.findViewById(R.id.tvRiderName);
        TextView tvRiderPhone = dialogView.findViewById(R.id.tvRiderPhone);
        Button btnCall = dialogView.findViewById(R.id.btnCall);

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



    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textStartPoint, textEndPoint, textDateTime, textPrice;
        Button riderDetailsButton, routeButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartLocation);
            textEndPoint = itemView.findViewById(R.id.textEndLocation);
            textDateTime = itemView.findViewById(R.id.textRideDateTime);
            textPrice = itemView.findViewById(R.id.textPrice);
            riderDetailsButton = itemView.findViewById(R.id.riderDetailsButton);
            routeButton = itemView.findViewById(R.id.routeButton);
        }
    }
}
