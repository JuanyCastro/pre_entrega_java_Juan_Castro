package app;

import java.util.ArrayList;

public class CrudCategorias extends CrudConsola<Categoria> {

    private final ArrayList<Categoria> categorias;

    public CrudCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre de la nueva categoría: ");
        categorias.add(new Categoria(nombre));
        System.out.println("Categoría creada correctamente.");
    }

    @Override
    public void listar() {
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías registradas.");
        } else {
            for (Categoria c : categorias) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Ingrese el ID de la categoría a modificar: ");
        for (Categoria c : categorias) {
            if (c.getId() == id) {
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                c.setNombre(nuevoNombre);
                System.out.println("Categoría actualizada: " + c);
                return;
            }
        }
        System.out.println("No se encontró una categoría con ese ID.");
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Ingrese el ID de la categoría a eliminar: ");
        boolean eliminado = categorias.removeIf(c -> c.getId() == id);
        if (eliminado) {
            System.out.println("Categoría eliminada correctamente.");
        } else {
            System.out.println("No se encontró una categoría con ese ID.");
        }
    }
}
