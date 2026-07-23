package dao;

import java.util.List;
import modelo.Libro;

// se usó interfaz -> LibroDAO define el contrato para el manejo de libros
// principio ISP (Interface Segregation)
public interface LibroDAO {

    void registrar(Libro libro);

    List<Libro> listarTodos();

    Libro buscarPorId(int id);

    boolean actualizar(Libro libro);

    boolean eliminar(int id);

    // Usado por PrestamoServicio para marcar DISPONIBLE / NO DISPONIBLE
    boolean actualizarDisponibilidad(int libroId, boolean disponible);

    //no se puede eliminar un libro con préstamos registrados
    boolean tienePrestamosRegistrados(int libroId);
}
