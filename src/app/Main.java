package app;

import dao.OrdenCompraDAO;
import dao.ProveedorDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final Scanner TECLADO = new Scanner(System.in);
    private static final ProveedorDAO proveedorDAO = new ProveedorDAO();
    private static final OrdenCompraDAO ordenDAO = new OrdenCompraDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> proveedorDAO.listar();
                    case 2 -> crearOrden();
                    case 3 -> agregarItem();
                    case 4 -> verOrden();
                    case 5 -> marcarRecibida();
                    case 0 -> System.out.println("Hasta luego.");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== COMPRAS Y PROVEEDORES ===");
        System.out.println("1. Listar proveedores");
        System.out.println("2. Crear orden de compra");
        System.out.println("3. Agregar item a una orden");
        System.out.println("4. Ver detalle de una orden");
        System.out.println("5. Marcar orden como recibida");
        System.out.println("0. Salir");
    }

    private static void crearOrden() throws SQLException {
        int idProveedor = leerEntero("Id del proveedor (ver opcion 1): ");
        int idOrden = ordenDAO.crearOrden(idProveedor);
        System.out.println("Orden creada con id " + idOrden);
    }

    private static void agregarItem() throws SQLException {
        int idOrden = leerEntero("Id de la orden: ");
        System.out.print("Descripcion del articulo: ");
        String descripcion = TECLADO.nextLine();
        int cantidad = leerEntero("Cantidad: ");
        double precio = leerDouble("Precio unitario: ");
        ordenDAO.agregarItem(idOrden, descripcion, cantidad, precio);
        System.out.println("Item agregado a la orden.");
    }

    private static void verOrden() throws SQLException {
        int idOrden = leerEntero("Id de la orden: ");
        ordenDAO.mostrarOrden(idOrden);
    }

    private static void marcarRecibida() throws SQLException {
        int idOrden = leerEntero("Id de la orden: ");
        boolean exito = ordenDAO.marcarRecibida(idOrden);
        System.out.println(exito ? "Orden marcada como recibida." : "No se encontro una orden pendiente con ese id.");
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!TECLADO.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            TECLADO.next();
        }
        int valor = TECLADO.nextInt();
        TECLADO.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!TECLADO.hasNextDouble()) {
            System.out.print("Ingrese un numero valido: ");
            TECLADO.next();
        }
        double valor = TECLADO.nextDouble();
        TECLADO.nextLine();
        return valor;
    }
}
