package dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.ConexionSQLite;
import dao.PrestamoDAO;
import modelo.Prestamo;

// clase de manejo de datos (DAO) de préstamos
// principio SRP (Single Responsibility): solo sabe hablar con la tabla "prestamo" en SQLite.
public class PrestamoDAOImpl implements PrestamoDAO {

    private ConexionSQLite conexionSQLite;

    public PrestamoDAOImpl(ConexionSQLite conexionSQLite) {
        this.conexionSQLite = conexionSQLite;
    }

    @Override
    public void registrar(Prestamo prestamo) {
        String sql = "INSERT INTO prestamo (usuario_id, libro_id, fecha_prestamo, fecha_devolucion, estado) " +
                "VALUES (?, ?, ?, ?, ?)";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, prestamo.getUsuarioId());
            ps.setInt(2, prestamo.getLibroId());
            ps.setString(3, prestamo.getFechaPrestamo());
            ps.setString(4, prestamo.getFechaDevolucion());
            ps.setString(5, prestamo.getEstado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar préstamo: " + e.getMessage());
        }
    }

    @Override
    public List<Prestamo> listarTodos() {
        return ejecutarListado("SELECT * FROM prestamo");
    }

    @Override
    public List<Prestamo> listarActivos() {
        return ejecutarListado("SELECT * FROM prestamo WHERE estado = 'ACTIVO'");
    }

    @Override
    public List<Prestamo> listarHistorial() {
        return ejecutarListado("SELECT * FROM prestamo ORDER BY id DESC");
    }

    @Override
    public Prestamo buscarActivoPorLibro(int libroId) {
        String sql = "SELECT * FROM prestamo WHERE libro_id = ? AND estado = 'ACTIVO'";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, libroId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return convertirFila(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar préstamo activo: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean registrarDevolucion(int prestamoId, String fechaDevolucion) {
        String sql = "UPDATE prestamo SET fecha_devolucion = ?, estado = 'DEVUELTO' WHERE id = ?";
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, fechaDevolucion);
            ps.setInt(2, prestamoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al registrar devolución: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean existePrestamoParaLibro(int libroId) {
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
            System.out.println("Error al verificar préstamos: " + e.getMessage());
        }
        return false;
    }

    // Método reutilizable para no repetir código (mismo patrón para listarTodos/listarActivos/historial)
    private List<Prestamo> ejecutarListado(String sql) {
        List<Prestamo> lista = new ArrayList<>();
        try {
            Connection con = conexionSQLite.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(convertirFila(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }
        return lista;
    }

    private Prestamo convertirFila(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int usuarioId = rs.getInt("usuario_id");
        int libroId = rs.getInt("libro_id");
        String fechaPrestamo = rs.getString("fecha_prestamo");
        String fechaDevolucion = rs.getString("fecha_devolucion");
        String estado = rs.getString("estado");
        return new Prestamo(id, usuarioId, libroId, fechaPrestamo, fechaDevolucion, estado);
    }
}
