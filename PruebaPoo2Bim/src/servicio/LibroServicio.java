package servicio;

import java.util.List;

import dao.LibroDAO;
import modelo.Libro;

// principio SRP (Single Responsibility)
// principio DIP (Dependency Inversion): depende de la interfaz LibroDAO
public class LibroServicio {

    private LibroDAO libroDAO;

    public LibroServicio(LibroDAO libroDAO) {
        this.libroDAO = libroDAO;
    }

    public void registrar(Libro libro) {
        libroDAO.registrar(libro);
        System.out.println("Libro registrado correctamente.");
    }

    public List<Libro> listarTodos() {
        return libroDAO.listarTodos();
    }

    public Libro buscarPorId(int id) {
        return libroDAO.buscarPorId(id);
    }

    public boolean actualizar(Libro libro) {
        return libroDAO.actualizar(libro);
    }

    //  no se puede eliminar un libro que tenga préstamos
    // registrados sin gestionar previamente la integridad de los datos.
    public boolean eliminar(int id) {
        if (libroDAO.tienePrestamosRegistrados(id)) {
            System.out.println("No se puede eliminar: el libro tiene préstamos registrados.");
            return false;
        }
        return libroDAO.eliminar(id);
    }
}
