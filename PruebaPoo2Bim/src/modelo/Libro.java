package modelo;

// principio SRP (Single Responsibility): Libro solo representa los datos de un libro,
public class Libro {

    // se usó encapsulamiento atributos privados 
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible; // true = disponible, false = prestado

    public Libro(int id, String titulo, String autor, String isbn, boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = disponible;
    }


    public Libro(String titulo, String autor, String isbn) {
        this(0, titulo, autor, isbn, true);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String mostrarInfo() {
        String estado = disponible ? "DISPONIBLE" : "NO DISPONIBLE";
        return "ID: " + id + " | Título: " + titulo + " | Autor: " + autor
                + " | ISBN: " + isbn + " | Estado: " + estado;
    }
}
