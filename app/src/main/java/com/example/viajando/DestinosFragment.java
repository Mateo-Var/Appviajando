package com.example.viajando;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class DestinosFragment extends Fragment {

    private RecyclerView recyclerView;
    private DestinoAdapter adapter;
    private List<Destino> listaDestinos = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_destinos, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewDestinos);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // AQUÍ ESTABA EL PROBLEMA: FALTABA BOGOTÁ
        listaDestinos.add(new Destino("Cartagena", "Ciudad amurallada, playas hermosas y cultura caribeña.", "$1,200", R.drawable.cartagena));
        listaDestinos.add(new Destino("Medellín", "Ciudad de la eterna primavera, innovadora y cultural.", "$950", R.drawable.medellin));
        // ✅ AGREGADA BOGOTÁ:
        listaDestinos.add(new Destino("Bogotá", "Capital de Colombia, centro cultural y político del país.", "$990", R.drawable.bogota));

        adapter = new DestinoAdapter(getContext(), listaDestinos);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(destino -> {
            DetalleDestinoFragment detalle = DetalleDestinoFragment.newInstance(destino);
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, detalle)
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}
