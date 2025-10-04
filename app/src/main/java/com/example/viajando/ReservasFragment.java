package com.example.viajando;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

public class ReservasFragment extends Fragment implements ReservaAdapter.OnReservaActionListener {

    private List<Reserva> reservas;
    private ReservaAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reservas, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewReservas);
        reservas = ReservaRepository.obtenerReservas();
        adapter = new ReservaAdapter(reservas, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        return view;
    }

    @Override
    public void onCancelarClick(Reserva reserva, int position) {
        // Elimina la reserva de la lista y actualiza
        reservas.remove(position);
        ReservaRepository.eliminarReserva(reserva);
        adapter.notifyItemRemoved(position);
        adapter.notifyItemRangeChanged(position, reservas.size());
        Toast.makeText(getContext(), "Reserva cancelada", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onConfirmarPagoClick(Reserva reserva, int position) {
        // Cambia estado y actualiza
        reserva.setEstado("Confirmada");
        ReservaRepository.actualizarReserva(reserva);
        adapter.notifyItemChanged(position);
        Toast.makeText(getContext(), "Reserva confirmada", Toast.LENGTH_SHORT).show();
    }
}

