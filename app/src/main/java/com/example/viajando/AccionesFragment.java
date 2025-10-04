package com.example.viajando;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccionesFragment extends Fragment {
    private SearchView searchView;
    private LinearLayout layoutResultados;

    // Listas y maps para datos de ciudades
    private final List<String> ciudades = new ArrayList<>();
    private final Map<String, String> descripcionCiudades = new HashMap<>();
    private final Map<String, Integer> imagenCiudades = new HashMap<>();
    private final Map<String, String> precioCiudades = new HashMap<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_acciones, container, false);

        searchView = view.findViewById(R.id.searchViewAcciones);
        layoutResultados = view.findViewById(R.id.layoutResultados);

        // Llena tus datos
        ciudades.add("Cartagena");
        ciudades.add("Medellín");
        ciudades.add("Bogotá");

        descripcionCiudades.put("Cartagena", "Ciudad amurallada, playas hermosas y cultura caribeña.");
        descripcionCiudades.put("Medellín", "Ciudad de la eterna primavera, innovadora y cultural.");
        descripcionCiudades.put("Bogotá", "Capital de Colombia, centro cultural y político del país.");

        imagenCiudades.put("Cartagena", R.drawable.cartagena);
        imagenCiudades.put("Medellín", R.drawable.medellin);
        imagenCiudades.put("Bogotá", R.drawable.bogota);

        precioCiudades.put("Cartagena", "$1,200");
        precioCiudades.put("Medellín", "$950");
        precioCiudades.put("Bogotá", "$990");

        // --- Búsqueda dinámicamente ---
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }
            @Override
            public boolean onQueryTextChange(String newText) {
                filtrarPorBusqueda(newText);
                return true;
            }
        });

        // Listeners categorías
        View catPlaya = view.findViewById(R.id.catPlaya);
        View catCiudad = view.findViewById(R.id.catCiudad);
        View catCultura = view.findViewById(R.id.catCultura);

        catPlaya.setOnClickListener(v -> mostrarTarjeta("Cartagena"));
        catCiudad.setOnClickListener(v -> mostrarTarjeta("Bogotá"));
        catCultura.setOnClickListener(v -> mostrarTarjeta("Medellín"));

        return view;
    }

    private void filtrarPorBusqueda(String texto) {
        layoutResultados.removeAllViews();
        if (texto == null || texto.trim().isEmpty()) {
            // Opcional: puedes limpiar resultados
            return;
        }
        String txt = texto.trim().toLowerCase();
        for (String ciudad : ciudades) {
            if (ciudad.toLowerCase().contains(txt)) {
                mostrarTarjeta(ciudad);
            }
        }
    }

    private void mostrarTarjeta(String ciudad) {
        if (!descripcionCiudades.containsKey(ciudad)) return;

        LinearLayout tarjeta = new LinearLayout(getContext());
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(12, 12, 12, 12);
        tarjeta.setBackgroundColor(Color.WHITE);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, 16);
        tarjeta.setLayoutParams(params);

        // Imagen
        ImageView img = new ImageView(getContext());
        img.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 180));
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        img.setImageResource(imagenCiudades.get(ciudad));
        tarjeta.addView(img);

        // Nombre
        TextView nombre = new TextView(getContext());
        nombre.setText(ciudad);
        nombre.setTextSize(20);
        nombre.setTextColor(Color.BLACK);
        nombre.setPadding(0,8,0,0);
        tarjeta.addView(nombre);

        // Descripción
        TextView desc = new TextView(getContext());
        desc.setText(descripcionCiudades.get(ciudad));
        desc.setTextSize(16);
        desc.setTextColor(Color.DKGRAY);
        desc.setPadding(0,4,0,0);
        tarjeta.addView(desc);

        // Precio
        TextView precio = new TextView(getContext());
        precio.setText(precioCiudades.getOrDefault(ciudad, "0"));
        precio.setTextSize(16);
        precio.setTextColor(Color.BLUE);
        precio.setPadding(0,4,0,0);
        tarjeta.addView(precio);

        layoutResultados.addView(tarjeta);
    }
}
