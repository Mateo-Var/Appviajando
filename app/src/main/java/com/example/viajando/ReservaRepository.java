package com.example.viajando;

import java.util.ArrayList;
import java.util.List;

public class ReservaRepository {
    private static final List<Reserva> reservas = new ArrayList<>();

    public static void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public static List<Reserva> obtenerReservas() {
        return new ArrayList<>(reservas);
    }

    // NUEVO: Eliminar una reserva
    public static void eliminarReserva(Reserva reserva) {
        reservas.remove(reserva);
    }

    // NUEVO: Actualizar una reserva (simple para memoria: ya se modifica la instancia en la lista)
    public static void actualizarReserva(Reserva reserva) {
        // Si algún día usas base de datos, actualizas aquí, pero por ahora no se necesita nada extra.
    }
}

