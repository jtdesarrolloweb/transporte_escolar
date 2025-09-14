package com.jtdesarrolloweb.transporte_escolar;

public class Administrativo extends Persona {
    private String cargo;

    public Administrativo(String nombre, int edad, String id, String cargo) {
        super(nombre, edad, id);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Administrativo: " + super.toString() + ", Cargo: " + cargo);
    }
}