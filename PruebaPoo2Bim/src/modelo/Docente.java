package modelo;

// se usó herencia 
// principio OCP (Open/Closed)
public class Docente extends Usuario {

    public Docente(int id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    public Docente(String nombre, String correo) {
        super(nombre, correo);
    }

    // se usó polimorfismo 
    @Override
    public String getTipo() {
        return "DOCENTE";
    }
}
