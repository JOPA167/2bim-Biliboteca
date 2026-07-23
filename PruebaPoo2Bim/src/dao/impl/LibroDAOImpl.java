package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionSQLite;
import dao.LibroDAO;
import modelo.Libro;

// clase de manejo de datos (DAO) de libros
// principio SRP (Single Responsibility): solo sabe hablar con la tabla "libro" en SQLite.
public class LibroDAOImpl implements LibroDAO {

    private ConexionSQLite conexionSQLite;

    public LibroDAOImpl(ConexionSQLite conexionSQLite) {
        this.conexionSQLite = conexionSQLite;
    }

    @Override
    public void registrar(Libro libro) {
        String sql = "INSERT INTO libro (titulo, autor, isbn, disponible) VALUES (?, ?, ?, ?)";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setInt(4, libro.isDisponible() ? 1 : 0);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar libro: " + e.getMessage());
        }
    }

    @Override
    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(convertirFila(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Libro buscarPorId(int id) {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return convertirFila(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar libro: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean actualizar(Libro libro) {
        String sql = "UPDATE libro SET titulo = ?, autor = ?, isbn = ?, disponible = ? WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setInt(4, libro.isDisponible() ? 1 : 0);
            ps.setInt(5, libro.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM libro WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizarDisponibilidad(int libroId, boolean disponible) {
        String sql = "UPDATE libro SET disponible = ? WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, disponible ? 1 : 0);
            ps.setInt(2, libroId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar disponibilidad: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean tienePrestamosRegistrados(int libroId) {
        String sql = "SELECT COUNT(*) AS total FROM prestamo WHERE libro_id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, libroId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar préstamos del libro: " + e.getMessage());
        }
        return false;
    }

    private Libro convertirFila(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String titulo = rs.getString("titulo");
        String autor = rs.getString("autor");
        String isbn = rs.getString("isbn");
        boolean disponible = rs.getInt("disponible") == 1;
        return new Libro(id, titulo, autor, isbn, disponible);
    }
}
