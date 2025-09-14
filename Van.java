package com.jtdesarrolloweb.transporte_escolar;

public class Van extends Vehiculo {
    private String color;

    public Van(String matricula, int capacidadMaxima, String color) {
        super(matricula, capacidadMaxima);
        this.color = color;
    }

    @Override
    public int calcularCapacidadDisponible() {
        return getCapacidadMaxima() - personas.size();
    }

    @Override
    public boolean agregarPersona(Persona persona) {
        if (personas.size() < getCapacidadMaxima()) {
            personas.add(persona);
            return true;
        }
        return false;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Van - Matrícula: " + getMatricula() + ", Color: " + color + ", Capacidad Máxima: " + getCapacidadMaxima() + ", Personas a bordo: " + personas.size());
        for (Persona p : personas) {
            p.mostrarInfo();
        }
    }
}