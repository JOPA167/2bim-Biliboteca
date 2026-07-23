package servicio;

import java.util.List;

import dao.UsuarioDAO;
import modelo.Usuario;
import util.ValidadorEmail;

// principio SRP (Single Responsibility)
// principio DIP (Dependency Inversion): depende de la interfaz UsuarioDAO, NO de la
// clase concreta 
public class UsuarioServicio {

    private UsuarioDAO usuarioDAO;

    public UsuarioServicio(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    // el correo electrónico del usuario debe ser validado.
    public boolean registrar(Usuario usuario) {
        if (!ValidadorEmail.esValido(usuario.getCorreo())) {
            System.out.println("Correo inválido. No se registró el usuario.");
            return false;
        }
        usuarioDAO.registrar(usuario);
        System.out.println("Usuario registrado correctamente.");
        return true;
    }

    // se usó principio de Liskov
    public List<Usuario> listarTodos() {
        return usuarioDAO.listarTodos();
       
    }

    public Usuario buscarPorId(int id) {
        return usuarioDAO.buscarPorId(id);
    }

    public boolean actualizar(Usuario usuario) {
        if (!ValidadorEmail.esValido(usuario.getCorreo())) {
            System.out.println("Correo inválido. No se actualizó el usuario.");
            return false;
        }
        return usuarioDAO.actualizar(usuario);
    }

    public boolean eliminar(int id) {
        return usuarioDAO.eliminar(id);
    }
}
