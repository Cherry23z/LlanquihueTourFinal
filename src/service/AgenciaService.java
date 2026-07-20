package service;

import interfaces.Registrable;
import model.*;

import java.util.ArrayList;
import java.util.List;

// Clase que administra la información de la agencia.
public class AgenciaService {

    private ArrayList<Cliente> clientes;
    private ArrayList<GuiaTuristico> guias;
    private ArrayList<Proveedor> proveedores;
    private ArrayList<Tour> tours;
    private ArrayList<Reserva> reservas;
    private List<Registrable> registrables;

    public AgenciaService() {
        clientes = new ArrayList<>();
        guias = new ArrayList<>();
        proveedores = new ArrayList<>();
        tours = new ArrayList<>();
        reservas = new ArrayList<>();
        registrables = new ArrayList<>();
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
        registrables.add(cliente);
    }

    public void agregarGuia(GuiaTuristico guia) {
        guias.add(guia);
        registrables.add(guia);
    }

    public void agregarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
        registrables.add(proveedor);
    }

    public void agregarTour(Tour tour) {
        tours.add(tour);
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void mostrarClientes() {
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
            System.out.println("------------------------");
        }
    }

    public void mostrarTours() {
        for (Tour tour : tours) {
            System.out.println(tour);
            System.out.println("------------------------");
        }
    }

    public void mostrarReservas() {
        for (Reserva reserva : reservas) {
            System.out.println(reserva);
            System.out.println("------------------------");
        }
    }

    public Cliente buscarClientePorRut(String rut) {
        for (Cliente cliente : clientes) {
            if (cliente.getRut().equalsIgnoreCase(rut)) {
                return cliente;
            }
        }
        return null;
    }

    public Tour buscarTourPorId(int id) {
        for (Tour tour : tours) {
            if (tour.getId() == id) {
                return tour;
            }
        }
        return null;
    }

    public void mostrarRegistrables() {
        for (Registrable registrable : registrables) {
            registrable.mostrarDatos();

            if (registrable instanceof Cliente) {
                System.out.println("Tipo: Cliente");
            } else if (registrable instanceof GuiaTuristico) {
                System.out.println("Tipo: Guía turístico");
            } else if (registrable instanceof Proveedor) {
                System.out.println("Tipo: Proveedor");
            }

            System.out.println("------------------------");
        }
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<GuiaTuristico> getGuias() {
        return guias;
    }

    public ArrayList<Proveedor> getProveedores() {
        return proveedores;
    }

    public ArrayList<Tour> getTours() {
        return tours;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
}