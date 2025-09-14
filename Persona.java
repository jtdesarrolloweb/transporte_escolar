package com.jtdesarrolloweb.transporte_escolar;

public abstract class Persona {
    private String nombre;
    private int edad;
    private String id;

    public Persona(String nombre, int edad, String id) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getId() {
        return id;
    }

    public abstract void mostrarInfo();

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", ID: " + id;
    }
}