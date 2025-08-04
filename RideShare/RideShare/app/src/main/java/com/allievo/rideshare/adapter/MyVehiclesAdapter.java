package com.allievo.rideshare.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.MyVehicles;
import com.allievo.rideshare.R;

import java.util.ArrayList;

public class MyVehiclesAdapter extends RecyclerView.Adapter<MyVehiclesAdapter.MyViewHolder> {

    private ArrayList<MyVehicles> myVehicles;
    private Context context;

    public MyVehiclesAdapter(ArrayList<MyVehicles> myVehicles, Context context) {
        this.myVehicles = myVehicles;
        this.context = context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_item_car, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        MyVehicles myVehicle = myVehicles.get(position);
        holder.tvModel.setText(String.format("Model: %s", myVehicle.getModel_name()));
        holder.tvMake.setText(String.format("Make: %s", myVehicle.getMake()));
        holder.tvType.setText(String.format("Type: %s", myVehicle.getType()));
        holder.tvGas.setText(String.format("Gas: %s", myVehicle.getGas()));
    }

    @Override
    public int getItemCount() {
        return myVehicles.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvModel, tvMake, tvType, tvGas;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvModel = itemView.findViewById(R.id.tvModel);
            tvMake = itemView.findViewById(R.id.tvMake);
            tvType = itemView.findViewById(R.id.tvType);
            tvGas = itemView.findViewById(R.id.tvGas);
        }
    }
}
