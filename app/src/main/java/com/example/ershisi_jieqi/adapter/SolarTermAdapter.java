package com.example.ershisi_jieqi.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.ershisi_jieqi.R;
import com.example.ershisi_jieqi.model.SolarTerm;

import java.util.List;

public class SolarTermAdapter extends RecyclerView.Adapter<SolarTermAdapter.ViewHolder> {

    private List<SolarTerm> termList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(SolarTerm term);
        void onFavoriteClick(SolarTerm term, int position);
    }

    public SolarTermAdapter(List<SolarTerm> termList, OnItemClickListener listener) {
        this.termList = termList;
        this.listener = listener;
    }

    public void updateList(List<SolarTerm> newList) {
        this.termList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_solar_term, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SolarTerm term = termList.get(position);
        holder.tvName.setText(term.getName());
        holder.tvDate.setText(term.getGregorianDate());
        holder.tvMeaning.setText(term.getMeaning());
        holder.tvTag.setText(term.getSeason());

        Glide.with(holder.itemView.getContext())
                .load(term.getImageUrl())
                .placeholder(android.R.color.darker_gray)
                .into(holder.ivImage);

        if (term.isFavorite()) {
            holder.ivFavorite.setImageResource(android.R.drawable.btn_star_big_on);
            holder.ivFavorite.setVisibility(View.VISIBLE);
        } else {
            holder.ivFavorite.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(term);
            }
        });
    }

    @Override
    public int getItemCount() {
        return termList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage, ivFavorite;
        TextView tvName, tvDate, tvMeaning, tvTag;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.iv_term_image);
            ivFavorite = itemView.findViewById(R.id.iv_favorite_icon);
            tvName = itemView.findViewById(R.id.tv_term_name);
            tvDate = itemView.findViewById(R.id.tv_term_date);
            tvMeaning = itemView.findViewById(R.id.tv_term_meaning);
            tvTag = itemView.findViewById(R.id.tv_term_tag);
        }
    }
}
