package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionSQLite;
import dao.UsuarioDAO;
import modelo.Docente;
import modelo.Estudiante;
import modelo.Investigador;
import modelo.Usuario;

// clase de manejo de datos (DAO) de usuarios
// principio SRP (Single Responsibility): solo sabe hablar con la tabla "usuario" en SQLite.
// implementa la interfaz UsuarioDAO -> es una implementación concreta de la abstracción
public class UsuarioDAOImpl implements UsuarioDAO {

    private ConexionSQLite conexionSQLite;

    public UsuarioDAOImpl(ConexionSQLite conexionSQLite) {
        this.conexionSQLite = conexionSQLite;
    }

    @Override
    public void registrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, correo, tipo) VALUES (?, ?, ?)";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getTipo());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
        }
    }

    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(convertirFila(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return convertirFila(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean actualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, correo = ?, tipo = ? WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getTipo());
            ps.setInt(4, usuario.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    // se usó polimorfismo
    // se usó principio de Liskov -> Estudiante/Docente/Investigador se pueden usar en
    // cualquier lugar donde se espera un Usuario, sin romper el comportamiento del sistema.
    private Usuario convertirFila(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String correo = rs.getString("correo");
        String tipo = rs.getString("tipo");

        Usuario usuario;
        switch (tipo) {
            case "DOCENTE":
                usuario = new Docente(id, nombre, correo);
                break;
            case "INVESTIGADOR":
                usuario = new Investigador(id, nombre, correo);
                break;
            case "ESTUDIANTE":
            default:
                usuario = new Estudiante(id, nombre, correo);
                break;
        }
        return usuario;
    }
}
