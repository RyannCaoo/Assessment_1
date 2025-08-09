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

import edu.monash.assessment_1.provider.CategoryObjects;

public class MyCategoryRecyclerAdapter extends RecyclerView.Adapter<MyCategoryRecyclerAdapter.CustomViewHolder> {
    ArrayList<CategoryObjects> data;
    public void setData(ArrayList<CategoryObjects> data) {
        this.data = data;
    }


    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.category_card_layout, parent, false);
        CustomViewHolder viewHolder = new CustomViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        holder.textViewId.setText(data.get(position).getCategoryId());
        holder.textViewName.setText(data.get(position).getCategoryName());
        holder.textViewCount.setText(String.valueOf(data.get(position).getEventCount()));
        if (data.get(position).getIsActive()) {
            holder.textViewActive.setText("Active");
        } else {
            holder.textViewActive.setText("Inactive");
        }

        holder.cardView.setOnClickListener(v -> {
            String eventLocation = data.get(position).getEventLocation();
            String categoryName = data.get(position).getCategoryName();

            // TODO: Launch new MapsActivity with Country Name in extras
            Context context = holder.cardView.getContext();
            Intent intent = new Intent(context, GoogleMapActivity.class);
            intent.putExtra("eventLocation", eventLocation);
            intent.putExtra("categoryName", categoryName);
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
        public TextView textViewId;
        public TextView textViewName;
        public TextView textViewCount;
        public TextView textViewActive;
        public View cardView;

        public CustomViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView;
            textViewId = itemView.findViewById(R.id.textView1);
            textViewName = itemView.findViewById(R.id.tvEventId);
            textViewCount = itemView.findViewById(R.id.textView4);
            textViewActive = itemView.findViewById(R.id.tvEventName);
        }
    }
}