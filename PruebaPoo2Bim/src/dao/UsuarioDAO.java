package dao;

import java.util.List;
import modelo.Usuario;

// se usó interfaz -> UsuarioDAO define QUÉ se puede hacer con usuarios, sin decir CÓMO.
// principio ISP (Interface Segregation): esta interfaz solo tiene métodos de usuario,
// principio DIP (Dependency Inversion)
public interface UsuarioDAO {

    void registrar(Usuario usuario);

    List<Usuario> listarTodos();

    Usuario buscarPorId(int id);

    boolean actualizar(Usuario usuario);

    boolean eliminar(int id);
}
