package com.jtdesarrolloweb.transporte_escolar;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehiculo {
    private String matricula;
    private int capacidadMaxima;
    protected List<Persona> personas;

    public Vehiculo(String matricula, int capacidadMaxima) {
        this.matricula = matricula;
        this.capacidadMaxima = capacidadMaxima;
        this.personas = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public abstract int calcularCapacidadDisponible();
    public abstract boolean agregarPersona(Persona persona);
    public abstract void mostrarInfo();
}