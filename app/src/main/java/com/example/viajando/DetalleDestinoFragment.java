package com.example.viajando;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class DetalleDestinoFragment extends Fragment {

    private static final String ARG_NOMBRE = "nombre";
    private static final String ARG_DESC = "descripcion";
    private static final String ARG_PRECIO = "precio";
    private static final String ARG_IMG = "imagen";

    public static DetalleDestinoFragment newInstance(Destino destino) {
        DetalleDestinoFragment fragment = new DetalleDestinoFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NOMBRE, destino.getNombre());
        args.putString(ARG_DESC, destino.getDescripcion());
        args.putString(ARG_PRECIO, destino.getPrecio());
        args.putInt(ARG_IMG, destino.getImagenResId());
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detalle_ciudad, container, false);

        ViewPager2 sliderCiudad = view.findViewById(R.id.sliderCiudad);
        TextView txtNombre = view.findViewById(R.id.txtNombreCiudad);
        TextView txtDesc = view.findViewById(R.id.txtDescripcionCiudad);
        TextView txtPrecio = view.findViewById(R.id.txtPrecioCiudad);
        Button btnReservar = view.findViewById(R.id.btnReservarCiudad);
        Button btnContactar = view.findViewById(R.id.btnContactarCiudad);
        Button btnVerEnMaps = view.findViewById(R.id.btnVerEnMaps);

        String nombreDestino = null;
        String precioDestino = null;
        int imagenResId = 0;

        if (getArguments() != null) {
            nombreDestino = getArguments().getString(ARG_NOMBRE);
            precioDestino = getArguments().getString(ARG_PRECIO);
            imagenResId = getArguments().getInt(ARG_IMG);

            txtNombre.setText(nombreDestino);
            txtDesc.setText(getArguments().getString(ARG_DESC));
            txtPrecio.setText(precioDestino);
        }

        // SLIDER CON TUS ARCHIVOS ESPECÍFICOS
        List<Object> sliderItems = new ArrayList<>();
        if (nombreDestino != null) {
            if (nombreDestino.equalsIgnoreCase("Cartagena")) {
                // Video desde raw + imágenes desde drawable
                sliderItems.add("android.resource://" + requireContext().getPackageName() + "/" + R.raw.videocartagena);
                sliderItems.add(R.drawable.cartagena);
                sliderItems.add(R.drawable.cartagena2);
            } else if (nombreDestino.equalsIgnoreCase("Bogotá")) {
                sliderItems.add("android.resource://" + requireContext().getPackageName() + "/" + R.raw.videobog);
                sliderItems.add(R.drawable.bogota);
                sliderItems.add(R.drawable.bogota2);
            } else if (nombreDestino.equalsIgnoreCase("Medellín") || nombreDestino.equalsIgnoreCase("Medellin")) {
                sliderItems.add("android.resource://" + requireContext().getPackageName() + "/" + R.raw.videomedellin);
                sliderItems.add(R.drawable.medellin);
                sliderItems.add(R.drawable.medellin2);
            } else {
                // Ciudad por defecto - solo imagen
                sliderItems.add(imagenResId);
            }
        }

        SliderCiudadAdapter sliderAdapter = new SliderCiudadAdapter(requireContext(), sliderItems);
        sliderCiudad.setAdapter(sliderAdapter);

        // Navega a ReservaFragment
        String finalNombreDestino = nombreDestino;
        String finalPrecioDestino = precioDestino;
        int finalImagenResId = imagenResId;
        btnReservar.setOnClickListener(v -> {
            ReservaFragment reservaFragment = ReservaFragment.newInstance(
                    finalNombreDestino,
                    finalPrecioDestino,
                    finalImagenResId
            );
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, reservaFragment)
                    .addToBackStack(null)
                    .commit();
        });

        btnContactar.setOnClickListener(v -> {
            String ciudad = txtNombre.getText().toString();
            MensajesFragment chat = BandejaMensajesFragment.getChat(ciudad);
            ((AppCompatActivity) requireContext()).getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, chat)
                    .addToBackStack(null)
                    .commit();
        });

        // Botón para Google Maps
        btnVerEnMaps.setOnClickListener(v -> {
            String mapUrl = "https://maps.google.com";
            String ciudad = txtNombre.getText().toString();

            if (ciudad.equalsIgnoreCase("Cartagena")) {
                mapUrl = "https://www.google.com/maps/place/Cartagena+de+Indias,+Provincia+de+Cartagena,+Bol%C3%ADvar/@10.4002805,-75.5497251,17066m/data=!3m2!1e3!4b1!4m6!3m5!1s0x8ef625e7ae9d1351:0xb161392e033f26ca!8m2!3d10.3932277!4d-75.4832311!16zL20vMGg0NW4?entry=ttu&g_ep=EgoyMDI1MTAwMS4wIKXMDSoASAFQAw%3D%3D";
            } else if (ciudad.equalsIgnoreCase("Bogotá")) {
                mapUrl = "https://www.google.com/maps/place/Bogot%C3%A1/@4.6486206,-74.2726172,69175m/data=!3m2!1e3!4b1!4m6!3m5!1s0x8e3f9bfd2da6cb29:0x239d635520a33914!8m2!3d4.7109886!4d-74.072092!16zL20vMDFkenlj?entry=ttu&g_ep=EgoyMDI1MTAwMS4wIKXMDSoASAFQAw%3D%3D";
            } else if (ciudad.equalsIgnoreCase("Medellín") || ciudad.equalsIgnoreCase("Medellin")) {
                mapUrl = "https://www.google.com/maps/place/Medell%C3%ADn,+Antioquia/@6.2443677,-75.6636128,34496m/data=!3m2!1e3!4b1!4m6!3m5!1s0x8e4428dfb80fad05:0x42137cfcc7b53b56!8m2!3d6.2476376!4d-75.5658153!16zL20vMDF4XzZz?entry=ttu&g_ep=EgoyMDI1MTAwMS4wIKXMDSoASAFQAw%3D%3D";
            }

            android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW,
                    android.net.Uri.parse(mapUrl));
            intent.setPackage("com.google.android.apps.maps");
            try {
                startActivity(intent);
            } catch (Exception e) {
                intent.setPackage(null);
                startActivity(intent);
            }
        });

        return view;
    }
}


