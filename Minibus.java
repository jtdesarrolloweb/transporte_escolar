package com.jtdesarrolloweb.transporte_escolar;

public class Minibus extends Vehiculo {
    private String tipo;

    public Minibus(String matricula, int capacidadMaxima, String tipo) {
        super(matricula, capacidadMaxima);
        this.tipo = tipo;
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
        System.out.println("Minibus - Matrícula: " + getMatricula() + ", Tipo: " + tipo + ", Capacidad Máxima: " + getCapacidadMaxima() + ", Personas a bordo: " + personas.size());
        for (Persona p : personas) {
            p.mostrarInfo();
        }
    }
}