package com.example.viajando;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

public class MensajesFragment extends Fragment {
    private static final String ARG_CIUDAD = "ciudad";
    private String ciudad;
    private LinearLayout layoutMensajes;
    private EditText editTextMensaje;
    private Button btnEnviarMensaje;
    private final List<String> mensajes = new ArrayList<>();

    public static MensajesFragment newInstance(String ciudad) {
        MensajesFragment fragment = new MensajesFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CIUDAD, ciudad);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mensajes, container, false);

        layoutMensajes = view.findViewById(R.id.layoutMensajes);
        editTextMensaje = view.findViewById(R.id.editTextMensaje);
        btnEnviarMensaje = view.findViewById(R.id.btnEnviarMensaje);

        if (getArguments() != null) {
            ciudad = getArguments().getString(ARG_CIUDAD, "");
            TextView txtTitulo = view.findViewById(R.id.txtTituloChat);
            if (txtTitulo != null) txtTitulo.setText(ciudad);
        }

        mostrarMensajes();

        btnEnviarMensaje.setOnClickListener(v -> {
            String texto = editTextMensaje.getText().toString().trim();
            if (!texto.isEmpty()) {
                agregarMensaje(texto);
                editTextMensaje.setText("");
            }
        });

        return view;
    }

    private void agregarMensaje(String texto) {
        mensajes.add(texto);
        TextView tv = new TextView(getContext());
        tv.setText(texto);

        // Burbujita visual
        tv.setBackgroundResource(R.drawable.bg_burbuja_mensaje);
        tv.setPadding(28, 16, 28, 16);
        tv.setTextSize(16f);
        // márgenes
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(18, 10, 18, 10);
        tv.setLayoutParams(params);

        layoutMensajes.addView(tv);

        // Scroll automático
        final ScrollView scroll = (ScrollView) layoutMensajes.getParent();
        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }

    private void mostrarMensajes() {
        layoutMensajes.removeAllViews();
        for (String m : mensajes) {
            TextView tv = new TextView(getContext());
            tv.setText(m);
            tv.setBackgroundResource(R.drawable.bg_burbuja_mensaje);
            tv.setPadding(28, 16, 28, 16);
            tv.setTextSize(16f);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(18, 10, 18, 10);
            tv.setLayoutParams(params);
            layoutMensajes.addView(tv);
        }
    }
}

