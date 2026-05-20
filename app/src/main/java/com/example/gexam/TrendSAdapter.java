package com.example.gexam;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TrendSAdapter extends RecyclerView.Adapter<TrendSAdapter.ViewHolder> {
    ArrayList<TrendSDomain> items;
    Context context;

    public TrendSAdapter(ArrayList<TrendSDomain> items){
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflator = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_trend_list, parent, false);
        context= parent.getContext();
        return new ViewHolder(inflator);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    // CLASE VIEWHOLDER
    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView titulo, subtitulo;
        ImageView imagen;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.textTitulo);
            subtitulo = itemView.findViewById(R.id.textSubtitulo);
            imagen = itemView.findViewById(R.id.imagen);
        }
    }
}
