package app;

import java.util.ArrayList;

public class CrudUsuarios extends CrudConsola<Usuario> {

    private final ArrayList<Usuario> usuarios;

    public CrudUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre del usuario: ");
        String email = leerTexto("Email: ");
        usuarios.add(new Usuario(nombre, email));
        System.out.println("Usuario creado correctamente.");
    }

    @Override
    public void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario u : usuarios) {
                System.out.println(u);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Ingrese el ID del usuario a modificar: ");
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                String nuevoEmail = leerTexto("Nuevo email: ");
                u.setNombre(nuevoNombre);
                u.setEmail(nuevoEmail);
                System.out.println("Usuario actualizado: " + u);
                return;
            }
        }
        System.out.println("No se encontró un usuario con ese ID.");
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Ingrese el ID del usuario a eliminar: ");
        boolean eliminado = usuarios.removeIf(u -> u.getId() == id);
        if (eliminado) {
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("No se encontró un usuario con ese ID.");
        }
    }
}

