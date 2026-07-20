package model;

// Clase que representa la dirección de una persona.
public class Direccion {

    private String calle;
    private String comuna;
    private String ciudad;
    private String region;

    // Constructor
    public Direccion(String calle, String comuna, String ciudad, String region) {
        this.calle = calle;
        this.comuna = comuna;
        this.ciudad = ciudad;
        this.region = region;
    }

    // Getters
    public String getCalle() {
        return calle;
    }

    public String getComuna() {
        return comuna;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getRegion() {
        return region;
    }

    // Setters
    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "Dirección: " + calle +
                ", " + comuna +
                ", " + ciudad +
                ", " + region;
    }
}