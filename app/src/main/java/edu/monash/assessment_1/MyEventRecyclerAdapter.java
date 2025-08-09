package edu.monash.assessment_1;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import edu.monash.assessment_1.provider.EventObjects;

public class MyEventRecyclerAdapter extends RecyclerView.Adapter<MyEventRecyclerAdapter.CustomViewHolder> {
    ArrayList<EventObjects> data;
    public void setData(ArrayList<EventObjects> data) {
        this.data = data;
    }

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_card_layout, parent, false);
        CustomViewHolder viewHolder = new CustomViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        holder.tvEventId.setText(data.get(position).getEventId());
        holder.tvEventName.setText(data.get(position).getEventName());
        holder.tvEventCategoryId.setText(data.get(position).getCategoryId());
        holder.tvEventTickets.setText(String.valueOf(data.get(position).getTickets()));
        if (data.get(position).getIsActive()) {
            holder.tvEventIsActive.setText("Active");
        } else {
            holder.tvEventIsActive.setText("Inactive");
        }

        holder.cardView.setOnClickListener(v -> {
            String newEventName = data.get(position).getEventName();

            // TODO: Launch new MapsActivity with Country Name in extras
            Context context = holder.cardView.getContext();
            Intent intent = new Intent(context, EventGoogleResult.class);
            intent.putExtra("newEventName", newEventName);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        if (this.data != null) {
            return this.data.size();
        }
        return 0;
    }

    public class CustomViewHolder extends RecyclerView.ViewHolder {
        public TextView tvEventId;
        public TextView tvEventName;
        public TextView tvEventCategoryId;
        public TextView tvEventTickets;
        public TextView tvEventIsActive;
        public View cardView;

        public CustomViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView;
            tvEventId = itemView.findViewById(R.id.tvEventId);
            tvEventName = itemView.findViewById(R.id.tvEventName);
            tvEventCategoryId = itemView.findViewById(R.id.tvEventCategoryId);
            tvEventTickets = itemView.findViewById(R.id.tvEventTickets);
            tvEventIsActive = itemView.findViewById(R.id.tvEventIsActive);
        }
    }
}