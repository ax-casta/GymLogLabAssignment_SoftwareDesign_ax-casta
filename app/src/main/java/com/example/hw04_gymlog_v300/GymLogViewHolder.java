package com.example.hw04_gymlog_v300;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class GymLogViewHolder extends RecyclerView.ViewHolder {

    private final TextView gymLogViewItem;

    public GymLogViewHolder(@NonNull View itemView) {
        super(itemView);
        gymLogViewItem = itemView.findViewById(R.id.recyclerItemTextView);
    }

    public void bind(String text) {
        gymLogViewItem.setText(text);
    }

    static GymLogViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.gym_log_recycler_item, parent, false);
        return new GymLogViewHolder(view);
    }
}
