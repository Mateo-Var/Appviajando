package com.example.viajando;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ExperienciaAdapter extends RecyclerView.Adapter<ExperienciaAdapter.VH> {

    private final List<Experiencia> items;
    private final Context ctx;

    public ExperienciaAdapter(Context ctx, List<Experiencia> items) {
        this.items = items;
        this.ctx = ctx;
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_experiencia, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH holder, int position) {
        Experiencia e = items.get(position);
        holder.tvNombre.setText(e.nombre);
        holder.tvComentario.setText(e.comentario);
        holder.img.setImageResource(e.avatarRes);

        // Evento de click (puedes quitarlo si no lo necesitas)
        holder.itemView.setOnClickListener(v ->
                Toast.makeText(ctx, "Ver experiencia de " + e.nombre, Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvNombre, tvComentario;

        VH(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgUsuario);
            tvNombre = itemView.findViewById(R.id.tvNombreUsuario);
            tvComentario = itemView.findViewById(R.id.tvComentario);
        }
    }
}
