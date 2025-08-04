package com.allievo.rideshare.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.Companion;
import com.allievo.rideshare.R;

import java.util.ArrayList;

public class RideCompanionAdapter extends RecyclerView.Adapter<RideCompanionAdapter.ViewHolder> {

    private ArrayList<Companion> companions;
    private Context context;

    public RideCompanionAdapter(ArrayList<Companion> companions, Context context) {
        this.companions = companions;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_companion_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Companion companion = companions.get(position);
        holder.textCompanionName.setText(companion.getSeeker_name());
        holder.textCompanionPhone.setText(String.format("Phone: %s", companion.getSeeker_phone()));
        holder.textCompanionStart.setText(String.format("From: %s", companion.getStart()));
        holder.textCompanionEnd.setText(String.format("To: %s", companion.getEnd()));
        holder.textDateTime.setText(String.format("Date: %s", companion.getDate_time()));
        holder.btnCallCompanion.setOnClickListener(v -> {
            String phoneNumber = companion.getSeeker_phone();
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + phoneNumber));

            if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
                context.startActivity(callIntent);
            } else {
                ActivityCompat.requestPermissions((Activity) context, new String[]{ android.Manifest.permission.CALL_PHONE}, 1);
            }
        });

    }

    @Override
    public int getItemCount() {
        return companions.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textCompanionName, textCompanionPhone, textCompanionStart, textCompanionEnd, textDateTime;
        ImageButton btnCallCompanion;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textCompanionName = itemView.findViewById(R.id.textCompanionName);
            textCompanionPhone = itemView.findViewById(R.id.textPhoneNumber);
            textCompanionStart = itemView.findViewById(R.id.textFrom);
            textCompanionEnd = itemView.findViewById(R.id.textTo);
            textDateTime = itemView.findViewById(R.id.textDateTime);
            btnCallCompanion = itemView.findViewById(R.id.btnCallCompanion);
        }
    }
}
