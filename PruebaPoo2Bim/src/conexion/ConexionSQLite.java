package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// clase de manejo de conexión a la base de datos
// principio SRP (Single Responsibility): esta clase SOLO abre/cierra la conexión
// y crea las tablas. No contiene lógica de negocio ni SQL de usuarios/libros/préstamos.
public class ConexionSQLite {

    private static final String URL = "jdbc:sqlite:biblioteca2.db";
    private Connection conexion;

    // Abrir conexión
    public Connection abrirConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL);
            }
        } catch (SQLException e) {
            // Controlar excepciones
            System.out.println("Error al abrir la conexión: " + e.getMessage());
        }
        return conexion;
    }

    // Cerrar recursos correctamente
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }

    // Ejecutar operaciones: crea las tablas si todavía no existen (se ejecuta al iniciar)
    public void inicializarBaseDeDatos() {
        String sqlUsuario = "CREATE TABLE IF NOT EXISTS usuario (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "correo TEXT NOT NULL," +
                "tipo TEXT NOT NULL" +
                ");";

        String sqlLibro = "CREATE TABLE IF NOT EXISTS libro (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT NOT NULL," +
                "autor TEXT NOT NULL," +
                "isbn TEXT," +
                "disponible INTEGER NOT NULL" +
                ");";

        String sqlPrestamo = "CREATE TABLE IF NOT EXISTS prestamo (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "usuario_id INTEGER NOT NULL," +
                "libro_id INTEGER NOT NULL," +
                "fecha_prestamo TEXT NOT NULL," +
                "fecha_devolucion TEXT," +
                "estado TEXT NOT NULL," +
                "FOREIGN KEY (usuario_id) REFERENCES usuario(id)," +
                "FOREIGN KEY (libro_id) REFERENCES libro(id)" +
                ");";

        try (Statement stmt = abrirConexion().createStatement()) {
            stmt.execute(sqlUsuario);
            stmt.execute(sqlLibro);
            stmt.execute(sqlPrestamo);
            System.out.println("Base de datos lista (biblioteca.db).");
        } catch (SQLException e) {
            System.out.println("Error al crear las tablas de la biblioteca: " + e.getMessage());
        }
    }
}
