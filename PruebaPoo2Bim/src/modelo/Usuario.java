package modelo;

// Clase abstracta: define la estructura común de todo usuario de la biblioteca.
// se usó clase abstracta -> Usuario no se puede instanciar directamente, solo sus hijas.
// principio SRP (Single Responsibility)
public abstract class Usuario {

    // se usó encapsulamiento -> atributos privados, accesibles solo mediante getters/setters
    private int id;
    private String nombre;
    private String correo;
   
    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }
    public Usuario(String nombre, String correo) {
        this(0, nombre, correo);
    }
 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Método abstracto
    public abstract String getTipo();

    // se usó polimorfismo -> cada clase hija puede sobrescribir este método
    public String mostrarInfo() {
        return "ID: " + id + " | Nombre: " + nombre + " | Correo: " + correo + " | Tipo: " + getTipo();
    }
}
