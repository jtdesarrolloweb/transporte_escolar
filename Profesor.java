package com.jtdesarrolloweb.transporte_escolar;

public class Profesor extends Persona {
    private String materia;

    public Profesor(String nombre, int edad, String id, String materia) {
        super(nombre, edad, id);
        this.materia = materia;
    }

    public String getMateria() {
        return materia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Profesor: " + super.toString() + ", Materia: " + materia);
    }
}