package com.allievo.rideshare.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.RiderRides;
import com.allievo.rideshare.R;
import com.allievo.rideshare.RiderIncomingRequestsActivity;
import com.allievo.rideshare.RidersCompanionActivity;

import java.util.ArrayList;

public class RidersRidesAdapter extends RecyclerView.Adapter<RidersRidesAdapter.ViewHolder> {

    private ArrayList<RiderRides> rides;
    private Context context;

    public RidersRidesAdapter(ArrayList<RiderRides> rides, Context context) {
        this.rides = rides;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_riders_rides, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RiderRides ride = rides.get(position);
        holder.textStartPoint.setText("From : " + ride.getStart());
        holder.textEndPoint.setText("To : " + ride.getEnd());
        holder.textDateTime.setText("Date & time : " + ride.getDate_time());
        holder.textVehicleType.setText("Vehicle type : " + ride.getVehicle_type());
        holder.textSeatsAvailable.setText("Seats : " + ride.getSeats());
        holder.requestsButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, RiderIncomingRequestsActivity.class);
            intent.putExtra("ride_id", ride.getId());
            context.startActivity(intent);
        });
        holder.companionButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, RidersCompanionActivity.class);
            intent.putExtra("ride_id", ride.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return rides.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textStartPoint, textEndPoint, textDateTime, textSeatsAvailable, textVehicleType;
        LinearLayout cardRideItem;
        Button requestsButton, companionButton;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            textSeatsAvailable = itemView.findViewById(R.id.textSeatsAvailable);
            textVehicleType = itemView.findViewById(R.id.textVehicleType);
            cardRideItem = itemView.findViewById(R.id.cardRideItem);
            requestsButton = itemView.findViewById(R.id.requestsButton);
            companionButton = itemView.findViewById(R.id.companionButton);
        }
    }
}
