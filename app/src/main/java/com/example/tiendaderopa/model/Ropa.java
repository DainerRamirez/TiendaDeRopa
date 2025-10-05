package com.example.tiendaderopa.model;

public class Ropa {
    private String nombre;
    private int precio;
    private int imagen;

    public Ropa(String nombre, int precio, int imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
    }

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public int getImagen() { return imagen; }
}