package com.example.viajando;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.HashMap;
import java.util.Map;

public class BandejaMensajesFragment extends Fragment {

    // mapa estático que guarda un MensajesFragment por ciudad
    private static final Map<String, MensajesFragment> chats = new HashMap<>();
    private LinearLayout layoutBandeja;
    private static BandejaMensajesFragment instance; // instancia visible (si está creada)

    public BandejaMensajesFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bandeja_mensajes, container, false);
        layoutBandeja = view.findViewById(R.id.layoutBandeja);

        // registrar la instancia actual
        instance = this;

        // poblar la bandeja con los chats que ya existan
        for (String ciudad : chats.keySet()) {
            agregarChatEnBandeja(ciudad);
        }

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // quitar referencia a instancia visible
        instance = null;
    }

    // método estático para crear/asegurar existencia del chat (llamable desde DestinosFragment)
    public static void agregarChat(String ciudad) {
        if (!chats.containsKey(ciudad)) {
            chats.put(ciudad, MensajesFragment.newInstance(ciudad));
        }
        // si la bandeja está visible, actualizar UI
        if (instance != null && instance.layoutBandeja != null) {
            instance.addChatToUI(ciudad);
        }
    }

    // devuelve el fragment del chat (crea si no existe)
    public static MensajesFragment getChat(String ciudad) {
        if (!chats.containsKey(ciudad)) {
            chats.put(ciudad, MensajesFragment.newInstance(ciudad));
        }
        return chats.get(ciudad);
    }

    // agrega una fila en la UI (asegura no duplicar usando tag)
    private void addChatToUI(String ciudad) {
        String tag = "chat_" + ciudad;
        if (layoutBandeja.findViewWithTag(tag) != null) return; // ya agregada

        agregarChatEnBandeja(ciudad);
    }

    private void agregarChatEnBandeja(String ciudad) {
        if (getContext() == null) return;

        TextView tv = new TextView(getContext());
        tv.setText(ciudad);
        tv.setPadding(24, 24, 24, 24);
        tv.setTextSize(16f);
        tv.setTag("chat_" + ciudad);
        tv.setBackgroundResource(R.drawable.bg_card); // opcional; si no existe, puedes comentar esta línea
        tv.setOnClickListener(v -> {
            MensajesFragment chat = chats.get(ciudad);
            if (chat == null) {
                chat = MensajesFragment.newInstance(ciudad);
                chats.put(ciudad, chat);
            }
            // abrir el MensajesFragment correspondiente
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, chat)
                    .addToBackStack(null)
                    .commit();
        });

        layoutBandeja.addView(tv);
    }
}
