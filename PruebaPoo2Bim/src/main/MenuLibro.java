package main;

import java.util.List;

import modelo.Libro;
import servicio.LibroServicio;
import util.EntradaUtil;

// principio SRP (Single Responsibility): solo maneja la interacción por consola de libros.
public class MenuLibro {

    private LibroServicio libroServicio;

    public MenuLibro(LibroServicio libroServicio) {
        this.libroServicio = libroServicio;
    }

    // menu de libros
    public void mostrar() {
        boolean regresar = false;
        while (!regresar) {
            System.out.println("\n========== LIBROS ===========");
            System.out.println("1. Registrar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Actualizar libro");
            System.out.println("5. Eliminar libro");
            System.out.println("6. Regresar");
            int opcion = EntradaUtil.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: registrarLibro(); break;
                case 2: listarLibros(); break;
                case 3: buscarLibro(); break;
                case 4: actualizarLibro(); break;
                case 5: eliminarLibro(); break;
                case 6: regresar = true; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarLibro() {
        String titulo = EntradaUtil.leerTexto("Título: ");
        String autor = EntradaUtil.leerTexto("Autor: ");
        String isbn = EntradaUtil.leerTexto("ISBN: ");

        Libro libro = new Libro(titulo, autor, isbn);
        libroServicio.registrar(libro);
    }

    private void listarLibros() {
        List<Libro> libros = libroServicio.listarTodos();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        for (Libro libro : libros) {
            System.out.println(libro.mostrarInfo());
        }
    }

    private void buscarLibro() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del libro: ");
        Libro libro = libroServicio.buscarPorId(id);
        if (libro == null) {
            System.out.println("Libro no encontrado.");
        } else {
            System.out.println(libro.mostrarInfo());
        }
    }

    private void actualizarLibro() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del libro a actualizar: ");
        Libro libro = libroServicio.buscarPorId(id);
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }
        String titulo = EntradaUtil.leerTexto("Nuevo título (" + libro.getTitulo() + "): ");
        String autor = EntradaUtil.leerTexto("Nuevo autor (" + libro.getAutor() + "): ");
        String isbn = EntradaUtil.leerTexto("Nuevo ISBN (" + libro.getIsbn() + "): ");

        libro.setTitulo(titulo.isEmpty() ? libro.getTitulo() : titulo);
        libro.setAutor(autor.isEmpty() ? libro.getAutor() : autor);
        libro.setIsbn(isbn.isEmpty() ? libro.getIsbn() : isbn);

        libroServicio.actualizar(libro);
        System.out.println("Libro actualizado correctamente.");
    }

    private void eliminarLibro() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del libro a eliminar: ");
        libroServicio.eliminar(id);
    }
}
