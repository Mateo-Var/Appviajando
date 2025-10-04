package com.example.viajando;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DestinoAdapter extends RecyclerView.Adapter<DestinoAdapter.DestinoViewHolder> {

    private Context context;
    private List<Destino> listaDestinos;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Destino destino);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public DestinoAdapter(Context context, List<Destino> listaDestinos) {
        this.context = context;
        this.listaDestinos = listaDestinos;
    }

    @NonNull
    @Override
    public DestinoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_destino, parent, false);
        return new DestinoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull DestinoViewHolder holder, int position) {
        Destino destino = listaDestinos.get(position);

        holder.txtNombre.setText(destino.getNombre());
        holder.txtDescripcion.setText(destino.getDescripcion());
        holder.txtPrecio.setText(destino.getPrecio());
        holder.imgDestino.setImageResource(destino.getImagenResId());

        holder.btnFav.setOnClickListener(v -> {
            FavoritosFragment.agregarFavorito(destino);
            Toast.makeText(context, destino.getNombre() + " agregado a favoritos", Toast.LENGTH_SHORT).show();
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(destino);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaDestinos.size();
    }

    public static class DestinoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgDestino;
        TextView txtNombre, txtDescripcion, txtPrecio;
        ImageButton btnFav;

        public DestinoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgDestino = itemView.findViewById(R.id.imgDestino);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
            txtPrecio = itemView.findViewById(R.id.txtPrecio);
            btnFav = itemView.findViewById(R.id.btnFav);
        }
    }
}
