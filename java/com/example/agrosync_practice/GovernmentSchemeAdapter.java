package com.example.agrosync_practice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class GovernmentSchemeAdapter extends RecyclerView.Adapter<GovernmentSchemeAdapter.SchemeViewHolder> {
    private List<GovernmentScheme> schemes;

    public GovernmentSchemeAdapter(List<GovernmentScheme> schemes) {
        this.schemes = schemes;
    }

    @Override
    public SchemeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_government_scheme, parent, false);
        return new SchemeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SchemeViewHolder holder, int position) {
        GovernmentScheme scheme = schemes.get(position);
        holder.nameTextView.setText(scheme.getName());
        holder.descriptionTextView.setText(scheme.getDescription());
    }

    @Override
    public int getItemCount() {
        return schemes.size();
    }

    public class SchemeViewHolder extends RecyclerView.ViewHolder {
        public TextView nameTextView;
        public TextView descriptionTextView;

        public SchemeViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.textViewSchemeName);
            descriptionTextView = itemView.findViewById(R.id.textViewSchemeDescription);
        }
    }
}