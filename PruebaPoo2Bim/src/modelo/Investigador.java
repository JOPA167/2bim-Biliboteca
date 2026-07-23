package modelo;

// se usó herencia 
// principio OCP (Open/Closed).
public class Investigador extends Usuario {

    public Investigador(int id, String nombre, String correo) {
        super(id, nombre, correo);
    }

    public Investigador(String nombre, String correo) {
        super(nombre, correo);
    }

    // se usó polimorfismo
    @Override
    public String getTipo() {
        return "INVESTIGADOR";
    }

}
