package model;

import interfaces.Registrable;

// Clase que representa a un cliente de la agencia.
public class Cliente extends Persona implements Registrable {

    private int idCliente;

    // Constructor
    public Cliente(int idCliente, String rut, String nombre, String telefono,
                   String correo, Direccion direccion) {

        super(rut, nombre, telefono, correo, direccion);
        this.idCliente = idCliente;
    }

    // Getter
    public int getIdCliente() {
        return idCliente;
    }

    // Setter
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "ID Cliente: " + idCliente + "\n" + super.toString();
    }
}