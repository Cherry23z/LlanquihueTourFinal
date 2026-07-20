package model;

// Clase que representa la reserva de un tour.
public class Reserva {

    private int idReserva;
    private Cliente cliente;
    private Tour tour;
    private String fecha;

    public Reserva(int idReserva, Cliente cliente, Tour tour, String fecha) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.tour = tour;
        this.fecha = fecha;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Reserva N° " + idReserva +
                "\nCliente: " + cliente.getNombre() +
                "\nTour: " + tour.getNombre() +
                "\nFecha: " + fecha;
    }
}