package com.allievo.rideshare.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.allievo.rideshare.ModelClass.Complaints;
import com.allievo.rideshare.R;

import java.util.ArrayList;

public class MyComplaintsAdapter extends RecyclerView.Adapter<MyComplaintsAdapter.ViewHolder> {

    private ArrayList<Complaints> complaints;
    private Context context;

    public MyComplaintsAdapter(ArrayList<Complaints> complaints, Context context) {
        this.complaints = complaints;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_complaint_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Complaints complaint = complaints.get(position);
        holder.tvTitle.setText(complaint.getTitle());
        holder.tvMessage.setText(complaint.getMessage());
        holder.tvReply.setText(complaint.getReply());
        if(complaint.getReply() == null) {
            holder.tvReply.setTextColor(context.getColor(R.color.red));
            holder.tvReply.setText("Reply : ");
        }
        else {
            holder.tvReply.setTextColor(context.getColor(R.color.green));
            holder.tvReply.setText(String.format("Reply : %s", complaint.getReply()));
        }
    }

    @Override
    public int getItemCount() {
        return complaints.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvMessage, tvReply;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvReply = itemView.findViewById(R.id.tvReply);
        }
    }
}
