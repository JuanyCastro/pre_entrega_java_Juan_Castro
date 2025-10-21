package app;

import java.util.ArrayList;

public class CrudPedidos extends CrudConsola<Pedido> {

    private final ArrayList<Pedido> pedidos;
    private final ArrayList<Producto> productos;

    public CrudPedidos(ArrayList<Pedido> pedidos, ArrayList<Producto> productos) {
        this.pedidos = pedidos;
        this.productos = productos;
    }

    @Override
    public void crear() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados. Cree uno antes de generar un pedido.");
            return;
        }

        Pedido pedido = new Pedido();
        int cantidadLineas = leerEntero("¿Cuántos productos desea agregar al pedido?: ");

        for (int i = 0; i < cantidadLineas; i++) {
            System.out.println("\nProductos disponibles:");
            for (Producto p : productos) {
                System.out.println(p.getId() + ") " + p.getDescripcion() + " - $" + p.getPrecioBase());
            }

            int idProd = leerEntero("Ingrese el ID del producto: ");
            Producto seleccionado = null;
            for (Producto p : productos) {
                if (p.getId() == idProd) {
                    seleccionado = p;
                    break;
                }
            }

            if (seleccionado != null) {
                int cantidad = leerEntero("Cantidad: ");
                pedido.agregarLinea(seleccionado, cantidad);
                System.out.println("Producto agregado al pedido.");
            } else {
                System.out.println("Producto no encontrado.");
            }
        }

        pedidos.add(pedido);
        System.out.println("Pedido creado correctamente.\n" + pedido);
    }

    @Override
    public void listar() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
        } else {
            for (Pedido p : pedidos) {
                System.out.println(p);
                System.out.println("-----------------------");
            }
        }
    }

    @Override
    public void actualizar() {
        System.out.println("Los pedidos no se modifican una vez generados.");
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Ingrese el ID del pedido a eliminar: ");
        boolean eliminado = pedidos.removeIf(p -> p.getId() == id);
        if (eliminado) {
            System.out.println("Pedido eliminado correctamente.");
        } else {
            System.out.println("No se encontró un pedido con ese ID.");
        }
    }
}

