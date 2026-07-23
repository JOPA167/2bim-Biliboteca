package main;

import java.util.List;

import modelo.Docente;
import modelo.Estudiante;
import modelo.Investigador;
import modelo.Usuario;
import servicio.UsuarioServicio;
import util.EntradaUtil;

// principio SRP (Single Responsibility)
public class MenuUsuario {

    private UsuarioServicio usuarioServicio;

    public MenuUsuario(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    // menu de usuarios
    public void mostrar() {
        boolean regresar = false;
        while (!regresar) {
            System.out.println("\n========= USUARIOS ==========");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Buscar usuario");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Regresar");
            int opcion = EntradaUtil.leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: registrarUsuario(); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuario(); break;
                case 4: actualizarUsuario(); break;
                case 5: eliminarUsuario(); break;
                case 6: regresar = true; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarUsuario() {
        String nombre = EntradaUtil.leerTexto("Nombre: ");
        String correo = EntradaUtil.leerTexto("Correo: ");

        System.out.println("Tipo de usuario: 1. Estudiante  2. Docente  3. Investigador");
        int tipo = EntradaUtil.leerEntero("Seleccione el tipo: ");

        // se usó polimorfismo -> según la opción, se crea una subclase distinta de Usuario
        Usuario usuario;
        switch (tipo) {
            case 2: usuario = new Docente(nombre, correo); break;
            case 3: usuario = new Investigador(nombre, correo); break;
            default: usuario = new Estudiante(nombre, correo); break;
        }

        usuarioServicio.registrar(usuario);
    }

    private void listarUsuarios() {
        List<Usuario> usuarios = usuarioServicio.listarTodos();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        // se usó polimorfismo -> mostrarInfo() se comporta según el tipo real del objeto
        for (Usuario usuario : usuarios) {
            System.out.println(usuario.mostrarInfo());
        }
    }

    private void buscarUsuario() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del usuario: ");
        Usuario usuario = usuarioServicio.buscarPorId(id);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
        } else {
            System.out.println(usuario.mostrarInfo());
        }
    }

    private void actualizarUsuario() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del usuario a actualizar: ");
        Usuario usuario = usuarioServicio.buscarPorId(id);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        String nombre = EntradaUtil.leerTexto("Nuevo nombre (" + usuario.getNombre() + "): ");
        String correo = EntradaUtil.leerTexto("Nuevo correo (" + usuario.getCorreo() + "): ");

        usuario.setNombre(nombre.isEmpty() ? usuario.getNombre() : nombre);
        usuario.setCorreo(correo.isEmpty() ? usuario.getCorreo() : correo);

        usuarioServicio.actualizar(usuario);
    }

    private void eliminarUsuario() {
        int id = EntradaUtil.leerEntero("Ingrese el ID del usuario a eliminar: ");
        boolean exito = usuarioServicio.eliminar(id);
        System.out.println(exito ? "Usuario eliminado." : "No se pudo eliminar el usuario.");
    }
}
