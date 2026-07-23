package modelo;

// principio SRP (Single Responsibility): Prestamo solo representa el préstamo de un libro,
public class Prestamo {

    // se usó encapsulamiento -> atributos privados con getters y setters
    private int id;
    private int usuarioId;
    private int libroId;
    private String fechaPrestamo;
    private String fechaDevolucion; // puede ser null si aún no se devuelve
    private String estado; // "ACTIVO" o "DEVUELTO"

    public Prestamo(int id, int usuarioId, int libroId, String fechaPrestamo,
                     String fechaDevolucion, String estado) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.libroId = libroId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
    }

    // Constructor para registrar un préstamo nuevo (nace ACTIVO y sin fecha de devolución)
    public Prestamo(int usuarioId, int libroId, String fechaPrestamo) {
        this(0, usuarioId, libroId, fechaPrestamo, null, "ACTIVO");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getLibroId() {
        return libroId;
    }

    public void setLibroId(int libroId) {
        this.libroId = libroId;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String mostrarInfo() {
        return "Préstamo #" + id + " | Usuario ID: " + usuarioId + " | Libro ID: " + libroId
                + " | Fecha préstamo: " + fechaPrestamo
                + " | Fecha devolución: " + (fechaDevolucion == null ? "-" : fechaDevolucion)
                + " | Estado: " + estado;
    }
}
