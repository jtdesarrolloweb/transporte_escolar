package com.jtdesarrolloweb.transporte_escolar;

public class Bus extends Vehiculo {
    private String ruta;

    public Bus(String matricula, int capacidadMaxima, String ruta) {
        super(matricula, capacidadMaxima);
        this.ruta = ruta;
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
        System.out.println("Bus - Matrícula: " + getMatricula() + ", Ruta: " + ruta + ", Capacidad Máxima: " + getCapacidadMaxima() + ", Personas a bordo: " + personas.size());
        for (Persona p : personas) {
            p.mostrarInfo();
        }
    }
}