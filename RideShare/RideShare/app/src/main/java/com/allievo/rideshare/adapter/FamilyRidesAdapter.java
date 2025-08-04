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

import com.allievo.rideshare.CoAcceptedDriverActivity;
import com.allievo.rideshare.CoFindRidersActivity;
import com.allievo.rideshare.CoMyRequestsActivity;
import com.allievo.rideshare.ModelClass.FamilyRides;
import com.allievo.rideshare.ModelClass.RiderRides;
import com.allievo.rideshare.R;
import com.allievo.rideshare.RiderIncomingRequestsActivity;
import com.allievo.rideshare.RidersCompanionActivity;

import java.util.ArrayList;

public class FamilyRidesAdapter extends RecyclerView.Adapter<FamilyRidesAdapter.ViewHolder> {

    private ArrayList<FamilyRides> rides;
    private Context context;
    private String type;

    public FamilyRidesAdapter(ArrayList<FamilyRides> rides, Context context, String type) {
        this.rides = rides;
        this.context = context;
        this.type = type;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_family_rides, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FamilyRides ride = rides.get(position);
        holder.textStartPoint.setText(String.format("From : %s", ride.getFrom_location()));
        holder.textEndPoint.setText(String.format("To : %s", ride.getTo_location()));
        holder.textDateTime.setText(String.format("Date & time : %s", ride.getDateTime()));
        holder.textVehicleType.setText(String.format("Vehicle type : %s", ride.getVehicle()));
        holder.textPrice.setText(String.format("Price : %s Rs.", ride.getPrice()));

        if(type.equals("past")){
            holder.requestsButton.setVisibility(View.GONE);
            holder.companionButton.setVisibility(View.VISIBLE);
            holder.findButton.setVisibility(View.GONE);
        } else if (type.equals("upcoming")) {
            holder.requestsButton.setVisibility(View.VISIBLE);
            holder.companionButton.setVisibility(View.VISIBLE);
            holder.findButton.setVisibility(View.VISIBLE);
        }
        holder.requestsButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, CoMyRequestsActivity.class);
            intent.putExtra("ride_id", ride.getId());
            context.startActivity(intent);
        });
        holder.companionButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, CoAcceptedDriverActivity.class);
            intent.putExtra("ride_id", ride.getId());
            context.startActivity(intent);
        });
        holder.findButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, CoFindRidersActivity.class);
            intent.putExtra("ride_id", ride.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return rides.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textStartPoint, textEndPoint, textDateTime, textVehicleType, textPrice;
        LinearLayout cardRideItem;
        Button requestsButton, companionButton, findButton;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textStartPoint = itemView.findViewById(R.id.textStartPoint);
            textEndPoint = itemView.findViewById(R.id.textEndPoint);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            textVehicleType = itemView.findViewById(R.id.textVehicleType);
            textPrice = itemView.findViewById(R.id.textPrice);
            cardRideItem = itemView.findViewById(R.id.cardRideItem);
            requestsButton = itemView.findViewById(R.id.requestsButton);
            companionButton = itemView.findViewById(R.id.companionButton);
            findButton = itemView.findViewById(R.id.findButton);
        }
    }
}
