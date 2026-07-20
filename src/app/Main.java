package app;

import model.*;
import service.AgenciaService;
import service.LectorArchivos;

import java.util.Scanner;

// Clase principal que permite utilizar el sistema mediante un menú.
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AgenciaService agencia = new AgenciaService();

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;

                case 2:
                    registrarGuia();
                    break;

                case 3:
                    registrarProveedor();
                    break;

                case 4:
                    registrarTour();
                    break;

                case 5:
                    registrarReserva();
                    break;

                case 6:
                    mostrarClientes();
                    break;

                case 7:
                    mostrarTours();
                    break;

                case 8:
                    mostrarReservas();
                    break;

                case 9:
                    agencia.mostrarRegistrables();
                    break;

                case 10:
                    leerArchivos();
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=================================");
        System.out.println("        LLANQUIHUE TOUR");
        System.out.println("=================================");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Registrar guía turístico");
        System.out.println("3. Registrar proveedor");
        System.out.println("4. Registrar tour");
        System.out.println("5. Registrar reserva");
        System.out.println("6. Mostrar clientes");
        System.out.println("7. Mostrar tours");
        System.out.println("8. Mostrar reservas");
        System.out.println("9. Mostrar personas registradas");
        System.out.println("10. Leer archivos de texto");
        System.out.println("0. Salir");
        System.out.println("=================================");
    }

    private static void registrarCliente() {
        System.out.println();
        System.out.println("--- REGISTRAR CLIENTE ---");

        int id = leerEntero("ID del cliente: ");

        System.out.print("RUT: ");
        String rut = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        Direccion direccion = solicitarDireccion();

        Cliente cliente = new Cliente(
                id,
                rut,
                nombre,
                telefono,
                correo,
                direccion
        );

        agencia.agregarCliente(cliente);
        cliente.registrar();
    }

    private static void registrarGuia() {
        System.out.println();
        System.out.println("--- REGISTRAR GUÍA TURÍSTICO ---");

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        System.out.print("RUT: ");
        String rut = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        Direccion direccion = solicitarDireccion();

        GuiaTuristico guia = new GuiaTuristico(
                especialidad,
                rut,
                nombre,
                telefono,
                correo,
                direccion
        );

        agencia.agregarGuia(guia);
        guia.registrar();
    }

    private static void registrarProveedor() {
        System.out.println();
        System.out.println("--- REGISTRAR PROVEEDOR ---");

        System.out.print("Nombre de la empresa: ");
        String empresa = scanner.nextLine();

        System.out.print("RUT: ");
        String rut = scanner.nextLine();

        System.out.print("Nombre del encargado: ");
        String nombre = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        Direccion direccion = solicitarDireccion();

        Proveedor proveedor = new Proveedor(
                empresa,
                rut,
                nombre,
                telefono,
                correo,
                direccion
        );

        agencia.agregarProveedor(proveedor);
        proveedor.registrar();
    }

    private static void registrarTour() {
        System.out.println();
        System.out.println("--- REGISTRAR TOUR ---");

        if (agencia.getGuias().isEmpty()) {
            System.out.println("Primero debe registrar un guía turístico.");
            return;
        }

        int id = leerEntero("ID del tour: ");

        System.out.print("Nombre del tour: ");
        String nombre = scanner.nextLine();

        System.out.print("Destino: ");
        String destino = scanner.nextLine();

        double precio = leerDouble("Precio: ");

        System.out.println();
        System.out.println("Guías disponibles:");

        for (int i = 0; i < agencia.getGuias().size(); i++) {
            GuiaTuristico guia = agencia.getGuias().get(i);

            System.out.println(
                    (i + 1) + ". " +
                            guia.getNombre() + " - " +
                            guia.getEspecialidad()
            );
        }

        int seleccion = leerEntero("Seleccione un guía: ");

        if (seleccion < 1 || seleccion > agencia.getGuias().size()) {
            System.out.println("Selección no válida.");
            return;
        }

        GuiaTuristico guiaSeleccionado =
                agencia.getGuias().get(seleccion - 1);

        Tour tour = new Tour(
                id,
                nombre,
                destino,
                precio,
                guiaSeleccionado
        );

        agencia.agregarTour(tour);

        System.out.println("Tour registrado correctamente.");
    }

    private static void registrarReserva() {
        System.out.println();
        System.out.println("--- REGISTRAR RESERVA ---");

        if (agencia.getClientes().isEmpty()) {
            System.out.println("Primero debe registrar un cliente.");
            return;
        }

        if (agencia.getTours().isEmpty()) {
            System.out.println("Primero debe registrar un tour.");
            return;
        }

        int idReserva = leerEntero("ID de la reserva: ");

        System.out.print("RUT del cliente: ");
        String rutCliente = scanner.nextLine();

        Cliente cliente = agencia.buscarClientePorRut(rutCliente);

        if (cliente == null) {
            System.out.println("No se encontró un cliente con ese RUT.");
            return;
        }

        System.out.println();
        agencia.mostrarTours();

        int idTour = leerEntero("Ingrese el ID del tour: ");

        Tour tour = agencia.buscarTourPorId(idTour);

        if (tour == null) {
            System.out.println("No se encontró un tour con ese ID.");
            return;
        }

        System.out.print("Fecha de la reserva: ");
        String fecha = scanner.nextLine();

        Reserva reserva = new Reserva(
                idReserva,
                cliente,
                tour,
                fecha
        );

        agencia.agregarReserva(reserva);

        System.out.println("Reserva registrada correctamente.");
    }

    private static Direccion solicitarDireccion() {
        System.out.println();
        System.out.println("Datos de la dirección");

        System.out.print("Calle: ");
        String calle = scanner.nextLine();

        System.out.print("Comuna: ");
        String comuna = scanner.nextLine();

        System.out.print("Ciudad: ");
        String ciudad = scanner.nextLine();

        System.out.print("Región: ");
        String region = scanner.nextLine();

        return new Direccion(calle, comuna, ciudad, region);
    }

    private static void mostrarClientes() {
        System.out.println();
        System.out.println("--- CLIENTES REGISTRADOS ---");

        if (agencia.getClientes().isEmpty()) {
            System.out.println("No existen clientes registrados.");
            return;
        }

        agencia.mostrarClientes();
    }

    private static void mostrarTours() {
        System.out.println();
        System.out.println("--- TOURS REGISTRADOS ---");

        if (agencia.getTours().isEmpty()) {
            System.out.println("No existen tours registrados.");
            return;
        }

        agencia.mostrarTours();
    }

    private static void mostrarReservas() {
        System.out.println();
        System.out.println("--- RESERVAS REGISTRADAS ---");

        if (agencia.getReservas().isEmpty()) {
            System.out.println("No existen reservas registradas.");
            return;
        }

        agencia.mostrarReservas();
    }

    private static void leerArchivos() {
        System.out.println();
        System.out.println("--- ARCHIVO DE CLIENTES ---");
        LectorArchivos.leerArchivo("data/clientes.txt");

        System.out.println();
        System.out.println("--- ARCHIVO DE GUÍAS ---");
        LectorArchivos.leerArchivo("data/guias.txt");

        System.out.println();
        System.out.println("--- ARCHIVO DE PROVEEDORES ---");
        LectorArchivos.leerArchivo("data/proveedores.txt");

        System.out.println();
        System.out.println("--- ARCHIVO DE TOURS ---");
        LectorArchivos.leerArchivo("data/tours.txt");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String valor = scanner.nextLine().replace(",", ".");
                return Double.parseDouble(valor);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }
}