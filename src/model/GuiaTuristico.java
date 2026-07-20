package model;

import interfaces.Registrable;

// Clase que representa a un guía turístico.
public class GuiaTuristico extends Persona implements Registrable {

    private String especialidad;

    public GuiaTuristico(String especialidad, String rut, String nombre,
                         String telefono, String correo, Direccion direccion) {

        super(rut, nombre, telefono, correo, direccion);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void registrar() {
        System.out.println("Guía turístico registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Especialidad: " + especialidad + "\n" + super.toString();
    }
}