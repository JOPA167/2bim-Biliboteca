package servicio;

import java.time.LocalDate;
import java.util.List;

import dao.LibroDAO;
import dao.PrestamoDAO;
import modelo.Libro;
import modelo.Prestamo;

// principio SRP (Single Responsibility): esta clase concentra TODAS las reglas de negocio
// de préstamos (disponibilidad, cambio de estado del libro, etc.), separado de cómo se
// guardan los datos (eso lo hacen los DAO).
// principio DIP (Dependency Inversion): depende de las interfaces PrestamoDAO y LibroDAO,
// no de sus implementaciones concretas.
public class PrestamoServicio {

    private PrestamoDAO prestamoDAO;
    private LibroDAO libroDAO;

    public PrestamoServicio(PrestamoDAO prestamoDAO, LibroDAO libroDAO) {
        this.prestamoDAO = prestamoDAO;
        this.libroDAO = libroDAO;
    }

    // Reglas de negocio 1 y 2:
    // 1. Un libro no puede prestarse si está marcado como no disponible.
    // 2. Al realizar un préstamo, el libro debe cambiar automáticamente a NO DISPONIBLE.
    public boolean registrarPrestamo(int usuarioId, int libroId) {
        Libro libro = libroDAO.buscarPorId(libroId);
        if (libro == null) {
            System.out.println("El libro no existe.");
            return false;
        }
        if (!libro.isDisponible()) {
            System.out.println("El libro no está disponible para préstamo.");
            return false;
        }

        String fechaHoy = LocalDate.now().toString();
        Prestamo prestamo = new Prestamo(usuarioId, libroId, fechaHoy);
        prestamoDAO.registrar(prestamo);
        libroDAO.actualizarDisponibilidad(libroId, false); // NO DISPONIBLE

        System.out.println("Préstamo registrado correctamente.");
        return true;
    }

    // Regla de negocio 3: al registrar una devolución, el libro debe cambiar a DISPONIBLE.
    public boolean registrarDevolucion(int libroId) {
        Prestamo prestamoActivo = prestamoDAO.buscarActivoPorLibro(libroId);
        if (prestamoActivo == null) {
            System.out.println("Este libro no tiene un préstamo activo.");
            return false;
        }

        String fechaHoy = LocalDate.now().toString();
        prestamoDAO.registrarDevolucion(prestamoActivo.getId(), fechaHoy);
        libroDAO.actualizarDisponibilidad(libroId, true); // DISPONIBLE

        System.out.println("Devolución registrada correctamente.");
        return true;
    }

    public List<Prestamo> listarTodos() {
        return prestamoDAO.listarTodos();
    }

    public List<Prestamo> listarActivos() {
        return prestamoDAO.listarActivos();
    }

    public List<Prestamo> listarHistorial() {
        return prestamoDAO.listarHistorial();
    }
}
