package main;

import conexion.ConexionSQLite;
import dao.LibroDAO;
import dao.PrestamoDAO;
import dao.UsuarioDAO;
import dao.impl.LibroDAOImpl;
import dao.impl.PrestamoDAOImpl;
import dao.impl.UsuarioDAOImpl;
import servicio.LibroServicio;
import servicio.PrestamoServicio;
import servicio.UsuarioServicio;
import util.EntradaUtil;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

// Clase principal: punto de entrada de la aplicación.
public class Main {

    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        ConexionSQLite conexionSQLite = new ConexionSQLite();
        conexionSQLite.inicializarBaseDeDatos();

        // principio DIP (Dependency Inversion)
        UsuarioDAO usuarioDAO = new UsuarioDAOImpl(conexionSQLite);
        LibroDAO libroDAO = new LibroDAOImpl(conexionSQLite);
        PrestamoDAO prestamoDAO = new PrestamoDAOImpl(conexionSQLite);

       //reciben las interfaces por constructor (inyección de dependencias manual)
        UsuarioServicio usuarioServicio = new UsuarioServicio(usuarioDAO);
        LibroServicio libroServicio = new LibroServicio(libroDAO);
        PrestamoServicio prestamoServicio = new PrestamoServicio(prestamoDAO, libroDAO);

        // 4) Menús: cada uno solo conoce su propio servicio
        MenuUsuario menuUsuario = new MenuUsuario(usuarioServicio);
        MenuLibro menuLibro = new MenuLibro(libroServicio);
        MenuPrestamo menuPrestamo = new MenuPrestamo(prestamoServicio);

        // menu principal
        boolean salir = false;
        while (!salir) {
            System.out.println("\n================================");
            System.out.println("SISTEMA DE BIBLIOTECA");
            System.out.println("================================");
            System.out.println("1. Gestionar usuarios");
            System.out.println("2. Gestionar libros");
            System.out.println("3. Gestionar préstamos");
            System.out.println("4. Consultar préstamos activos");
            System.out.println("5. Consultar historial");
            System.out.println("6. Salir");
            int opcion = EntradaUtil.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: menuUsuario.mostrar(); break;
                case 2: menuLibro.mostrar(); break;
                case 3: menuPrestamo.mostrar(); break;
                case 4: prestamoServicio.listarActivos().forEach(p -> System.out.println(p.mostrarInfo())); break;
                case 5: prestamoServicio.listarHistorial().forEach(p -> System.out.println(p.mostrarInfo())); break;
                case 6:
                    salir = true;
                    System.out.println("Cerrando conexión y saliendo del sistema...");
                    conexionSQLite.cerrarConexion();
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
