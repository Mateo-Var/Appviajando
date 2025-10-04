package com.example.viajando;

public class Reserva {
    private String nombreDestino;
    private String precio;
    private int imagen;
    private String fecha;
    private String estado;

    public Reserva(String nombreDestino, String precio, int imagen, String fecha, String estado) {
        this.nombreDestino = nombreDestino;
        this.precio = precio;
        this.imagen = imagen;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Getters existentes...
    public String getNombreDestino() { return nombreDestino; }
    public String getPrecio() { return precio; }
    public int getImagen() { return imagen; }
    public String getFecha() { return fecha; }
    public String getEstado() { return estado; }

    // AGREGAR ESTE SETTER
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
