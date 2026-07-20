package model;

// Clase base que representa a una persona del sistema.
public class Persona {

    private String rut;
    private String nombre;
    private String telefono;
    private String correo;
    private Direccion direccion;

    // Constructor
    public Persona(String rut, String nombre, String telefono, String correo, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    // Getters
    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    // Setters
    public void setRut(String rut) {
        this.rut = rut;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Rut: " + rut +
                "\nNombre: " + nombre +
                "\nTeléfono: " + telefono +
                "\nCorreo: " + correo +
                "\n" + direccion;
    }
}