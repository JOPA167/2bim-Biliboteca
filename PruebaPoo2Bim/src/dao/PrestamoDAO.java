package dao;

import java.util.List;
import modelo.Prestamo;

// se usó interfaz -> PrestamoDAO define el contrato para el manejo de préstamos
// principio ISP (Interface Segregation): interfaz pequeña, solo para préstamos.
public interface PrestamoDAO {

    void registrar(Prestamo prestamo);

    List<Prestamo> listarTodos();

    List<Prestamo> listarActivos();

    // Historial completo de préstamos (activos + devueltos)
    List<Prestamo> listarHistorial();

    // Busca el préstamo ACTIVO de un libro específico (un libro solo tiene uno activo a la vez)
    Prestamo buscarActivoPorLibro(int libroId);

    boolean registrarDevolucion(int prestamoId, String fechaDevolucion);

    boolean existePrestamoParaLibro(int libroId);
}
