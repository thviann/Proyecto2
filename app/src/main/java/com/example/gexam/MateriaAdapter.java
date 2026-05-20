package com.example.gexam;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MateriaAdapter extends RecyclerView.Adapter<MateriaAdapter.ViewHolder> {

    public interface OnMateriaListener {
        void onMateriaClick(String nombre);

        void onMateriaEliminar(int position);
    }

    private final ArrayList<String> materias;
    private final OnMateriaListener listener;

    public MateriaAdapter(ArrayList<String> materias, OnMateriaListener listener) {
        this.materias = materias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_materia, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String nombre = materias.get(position);
        holder.textNombre.setText(nombre);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMateriaClick(nombre);
            }
        });

        holder.btnEliminar.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onMateriaEliminar(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return materias.size();
    }

    public void agregar(String nombre) {
        materias.add(nombre);
        notifyItemInserted(materias.size() - 1);
    }

    public void eliminar(int position) {
        if (position >= 0 && position < materias.size()) {
            materias.remove(position);
            notifyItemRemoved(position);
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textNombre;
        ImageButton btnEliminar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            textNombre = itemView.findViewById(R.id.textNombreMateria);
            btnEliminar = itemView.findViewById(R.id.btnEliminarMateria);
        }
    }
}
