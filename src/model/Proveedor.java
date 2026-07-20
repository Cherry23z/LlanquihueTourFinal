package model;

import interfaces.Registrable;

// Clase que representa a un proveedor de servicios.
public class Proveedor extends Persona implements Registrable {

    private String empresa;

    public Proveedor(String empresa, String rut, String nombre,
                     String telefono, String correo, Direccion direccion) {

        super(rut, nombre, telefono, correo, direccion);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    @Override
    public void registrar() {
        System.out.println("Proveedor registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Empresa: " + empresa + "\n" + super.toString();
    }
}