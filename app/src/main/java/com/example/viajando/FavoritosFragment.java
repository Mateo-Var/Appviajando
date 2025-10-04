package com.example.viajando;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.List;

public class FavoritosFragment extends Fragment {
    private static final List<Destino> favoritos = new ArrayList<>();
    private LinearLayout layoutFavoritos;

    public FavoritosFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favoritos, container, false);
        layoutFavoritos = view.findViewById(R.id.layoutFavoritos);
        mostrarFavoritos();
        return view;
    }

    public static void agregarFavorito(Destino destino) {
        if (!favoritos.contains(destino)) {
            favoritos.add(destino);
        }
    }

    private void mostrarFavoritos() {
        int children = layoutFavoritos.getChildCount();
        while (children > 1) {
            layoutFavoritos.removeViewAt(1);
            children--;
        }
        Context context = getContext();
        if (context == null) return;

        for (Destino d : favoritos) {
            CardView card = new CardView(context);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.setMargins(16, 16, 16, 16);
            card.setLayoutParams(cardParams);
            card.setRadius(16f);
            card.setCardElevation(6f);

            LinearLayout innerLayout = new LinearLayout(context);
            innerLayout.setOrientation(LinearLayout.VERTICAL);
            innerLayout.setPadding(12,12,12,12);

            ImageView img = new ImageView(context);
            img.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 200));
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);
            img.setImageResource(d.getImagenResId());
            innerLayout.addView(img);

            TextView nombre = new TextView(context);
            nombre.setText(d.getNombre());
            nombre.setTextSize(18f);
            nombre.setTextColor(getResources().getColor(android.R.color.black));
            nombre.setPadding(0,8,0,0);
            innerLayout.addView(nombre);

            TextView desc = new TextView(context);
            desc.setText(d.getDescripcion());
            desc.setTextSize(14f);
            desc.setTextColor(getResources().getColor(android.R.color.darker_gray));
            desc.setPadding(0,4,0,0);
            innerLayout.addView(desc);

            TextView precio = new TextView(context);
            precio.setText(d.getPrecio());
            precio.setTextSize(16f);
            precio.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            precio.setPadding(0,4,0,0);
            innerLayout.addView(precio);

            card.addView(innerLayout);

            card.setOnClickListener(v -> {
                DetalleDestinoFragment detalle = DetalleDestinoFragment.newInstance(d);
                getParentFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, detalle)
                        .addToBackStack(null)
                        .commit();
            });

            layoutFavoritos.addView(card);
        }
    }
}
