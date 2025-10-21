package app;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        final ArrayList<Producto> productos = new ArrayList<>();
        final ArrayList<Categoria> categorias = new ArrayList<>();
        final ArrayList<Usuario> usuarios = new ArrayList<>();
        final ArrayList<Pedido> pedidos = new ArrayList<>();

        final CrudProductos crudProd = new CrudProductos(productos, categorias);
        final CrudCategorias crudCat = new CrudCategorias(categorias);
        final CrudUsuarios crudUser = new CrudUsuarios(usuarios);
        final CrudPedidos crudPed = new CrudPedidos(pedidos, productos);

        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1) CRUD de Productos");
            System.out.println("2) CRUD de Categorías");
            System.out.println("3) CRUD de Usuarios");
            System.out.println("4) CRUD de Pedidos");
            System.out.println("0) Salir");

            opcion = crudProd.leerEntero("Opción: ");

            switch (opcion) {
                case 1 -> ejecutarMenuCrud(crudProd);
                case 2 -> ejecutarMenuCrud(crudCat);
                case 3 -> ejecutarMenuCrud(crudUser);
                case 4 -> ejecutarMenuCrud(crudPed);
                case 0 -> System.out.println("Programa finalizado. ¡Hasta luego!");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private static <T extends CrudConsola<?>> void ejecutarMenuCrud(T crud) {
        int op;
        do {
            crud.mostrarOpciones();
            op = crud.leerEntero("");
            switch (op) {
                case 1 -> crud.crear();
                case 2 -> crud.listar();
                case 3 -> crud.actualizar();
                case 4 -> crud.eliminar();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }
}
