package main;

import java.util.List;

import modelo.Prestamo;
import servicio.PrestamoServicio;
import util.EntradaUtil;

// principio SRP (Single Responsibility): solo maneja la interacción por consola de préstamos.
public class MenuPrestamo {

    private PrestamoServicio prestamoServicio;

    public MenuPrestamo(PrestamoServicio prestamoServicio) {
        this.prestamoServicio = prestamoServicio;
    }

    // menu de préstamos
    public void mostrar() {
        boolean regresar = false;
        while (!regresar) {
            System.out.println("\n======== PRÉSTAMOS ==========");
            System.out.println("1. Registrar préstamo");
            System.out.println("2. Listar préstamos");
            System.out.println("3. Registrar devolución");
            System.out.println("4. Consultar préstamos activos");
            System.out.println("5. Consultar historial");
            System.out.println("6. Regresar");
            int opcion = EntradaUtil.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: registrarPrestamo(); break;
                case 2: listarPrestamos(); break;
                case 3: registrarDevolucion(); break;
                case 4: consultarActivos(); break;
                case 5: consultarHistorial(); break;
                case 6: regresar = true; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarPrestamo() {
        int usuarioId = EntradaUtil.leerEntero("ID del usuario: ");
        int libroId = EntradaUtil.leerEntero("ID del libro: ");
        prestamoServicio.registrarPrestamo(usuarioId, libroId);
    }

    private void listarPrestamos() {
        mostrarLista(prestamoServicio.listarTodos(), "No hay préstamos registrados.");
    }

    private void registrarDevolucion() {
        int libroId = EntradaUtil.leerEntero("ID del libro a devolver: ");
        prestamoServicio.registrarDevolucion(libroId);
    }

    private void consultarActivos() {
        mostrarLista(prestamoServicio.listarActivos(), "No hay préstamos activos.");
    }

    private void consultarHistorial() {
        mostrarLista(prestamoServicio.listarHistorial(), "No hay historial de préstamos.");
    }

    // Método reutilizable para no repetir el mismo bucle de impresión en cada opción
    private void mostrarLista(List<Prestamo> prestamos, String mensajeVacio) {
        if (prestamos.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }
        for (Prestamo prestamo : prestamos) {
            System.out.println(prestamo.mostrarInfo());
        }
    }
}
