package modelo;

// se usó herencia 
// principio OCP (Open/Closed)

public class Estudiante extends Usuario {

    public Estudiante(int id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    public Estudiante(String nombre, String correo) {
        super(nombre, correo);
    }

    // se usó polimorfismo 
    @Override
    public String getTipo() {
        return "ESTUDIANTE";
    }
}
