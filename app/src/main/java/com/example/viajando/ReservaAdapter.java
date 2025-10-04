package com.example.viajando;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ReservaAdapter extends RecyclerView.Adapter<ReservaAdapter.ReservaViewHolder> {

    private List<Reserva> reservas;
    private OnReservaActionListener listener;

    public interface OnReservaActionListener {
        void onCancelarClick(Reserva reserva, int position);
        void onConfirmarPagoClick(Reserva reserva, int position);
    }

    public ReservaAdapter(List<Reserva> reservas, OnReservaActionListener listener) {
        this.reservas = reservas;
        this.listener = listener;
    }

    public static class ReservaViewHolder extends RecyclerView.ViewHolder {
        ImageView imgReserva;
        TextView txtNombreReserva, txtPrecioReserva, txtFechaReserva, txtEstadoReserva;
        Button btnCancelar, btnConfirmarPago;

        public ReservaViewHolder(View itemView) {
            super(itemView);
            imgReserva = itemView.findViewById(R.id.imgReserva);
            txtNombreReserva = itemView.findViewById(R.id.txtNombreReserva);
            txtPrecioReserva = itemView.findViewById(R.id.txtPrecioReserva);
            txtFechaReserva = itemView.findViewById(R.id.txtFechaReserva);
            txtEstadoReserva = itemView.findViewById(R.id.txtEstadoReserva);
            btnCancelar = itemView.findViewById(R.id.btnCancelar);
            btnConfirmarPago = itemView.findViewById(R.id.btnConfirmarPago);
        }
    }

    @NonNull
    @Override
    public ReservaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reserva, parent, false);
        return new ReservaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservaViewHolder holder, int position) {
        Reserva r = reservas.get(position);
        holder.imgReserva.setImageResource(r.getImagen());
        holder.txtNombreReserva.setText(r.getNombreDestino());
        holder.txtPrecioReserva.setText(r.getPrecio());
        holder.txtFechaReserva.setText(r.getFecha());
        holder.txtEstadoReserva.setText(r.getEstado());

        // Cambia color del fondo del estado (soporte para distintas versiones de Android)
        if (r.getEstado() != null && r.getEstado().equalsIgnoreCase("Confirmada")) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                holder.txtEstadoReserva.setBackground(holder.itemView.getContext().getDrawable(R.drawable.bg_estado_confirmada));
            } else {
                holder.txtEstadoReserva.setBackgroundResource(R.drawable.bg_estado_confirmada);
            }
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                holder.txtEstadoReserva.setBackground(holder.itemView.getContext().getDrawable(R.drawable.bg_estado));
            } else {
                holder.txtEstadoReserva.setBackgroundResource(R.drawable.bg_estado);
            }
        }

        // Configurar listeners de botones
        holder.btnCancelar.setOnClickListener(v -> {
            if(listener != null) {
                listener.onCancelarClick(r, position);
            }
        });

        holder.btnConfirmarPago.setOnClickListener(v -> {
            if(listener != null) {
                listener.onConfirmarPagoClick(r, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return reservas.size();
    }
}
