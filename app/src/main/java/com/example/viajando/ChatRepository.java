package com.example.viajando;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChatRepository {
    private static final Map<String, List<String>> mensajesPorCiudad = new HashMap<>();

    public static void agregarMensaje(String ciudad, String mensaje) {
        List<String> lista = mensajesPorCiudad.get(ciudad);
        if (lista == null) {
            lista = new ArrayList<>();
            mensajesPorCiudad.put(ciudad, lista);
        }
        lista.add(mensaje);
    }

    public static List<String> obtenerMensajes(String ciudad) {
        List<String> lista = mensajesPorCiudad.get(ciudad);
        if (lista == null) return new ArrayList<>();
        return lista;
    }
}
