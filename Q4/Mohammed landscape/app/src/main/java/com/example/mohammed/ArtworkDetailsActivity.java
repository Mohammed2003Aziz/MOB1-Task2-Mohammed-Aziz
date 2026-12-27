package com.example.mohammed;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ArtworkDetailsActivity extends RecyclerView.Adapter<ArtworkDetailsActivity.AffirmationViewHolder> {

    private final List<Artwork> items;

    public ArtworkDetailsActivity(List<Artwork> items) {
        this.items = items;
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle;
        TextView tvDesc;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivAffirmationImage);
            tvTitle = itemView.findViewById(R.id.tvAffirmationTitle);
            tvDesc = itemView.findViewById(R.id.tvAffirmationDesc);
        }
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_artwork_details, parent, false);
        return new AffirmationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Artwork item = items.get(position);
        holder.ivImage.setImageResource(item.getImageResId());
        holder.tvTitle.setText(item.getTitle());
        holder.tvDesc.setText(item.getDescription());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}