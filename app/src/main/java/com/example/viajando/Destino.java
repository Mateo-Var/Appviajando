package com.example.viajando;

public class Destino {
    private String nombre;
    private String descripcion;
    private String precio;
    private int imagenResId;

    public Destino(String nombre, String descripcion, String precio, int imagenResId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagenResId = imagenResId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPrecio() {
        return precio;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    // para usar contains en listas
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Destino)) return false;
        Destino d = (Destino) obj;
        return this.nombre.equals(d.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}
