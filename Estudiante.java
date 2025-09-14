package com.jtdesarrolloweb.transporte_escolar;

public class Estudiante extends Persona {
    private String grado;

    public Estudiante(String nombre, int edad, String id, String grado) {
        super(nombre, edad, id);
        this.grado = grado;
    }

    public String getGrado() {
        return grado;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Estudiante: " + super.toString() + ", Grado: " + grado);
    }
}