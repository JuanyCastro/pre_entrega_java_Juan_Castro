package app;

import java.util.ArrayList;

public class CrudProductos extends CrudConsola<Producto> {

    private final ArrayList<Producto> productos;
    private final ArrayList<Categoria> categorias;

    public CrudProductos(ArrayList<Producto> productos, ArrayList<Categoria> categorias) {
        this.productos = productos;
        this.categorias = categorias;
    }

    @Override
    public void crear() {
        System.out.println("1) Crear Artículo");
        System.out.println("2) Crear Servicio");
        int opcion = leerEntero("Seleccione una opción: ");

        if (opcion == 1) {
            String descripcion = leerTexto("Descripción: ");
            double precio = leerDouble("Precio base: ");
            if (categorias.isEmpty()) {
                System.out.println("No hay categorías cargadas. Cree una primero.");
                return;
            }

            System.out.println("Categorías disponibles:");
            for (Categoria c : categorias) {
                System.out.println(c.getId() + ") " + c.getNombre());
            }

            int idCat = leerEntero("Ingrese el ID de la categoría: ");
            Categoria seleccionada = null;
            for (Categoria c : categorias) {
                if (c.getId() == idCat) {
                    seleccionada = c;
                    break;
                }
            }

            if (seleccionada != null) {
                productos.add(new Articulo(descripcion, precio, seleccionada));
                System.out.println("Artículo creado correctamente.");
            } else {
                System.out.println("Categoría no válida.");
            }

        } else if (opcion == 2) {
            String descripcion = leerTexto("Descripción: ");
            double precio = leerDouble("Precio base: ");
            int duracion = leerEntero("Duración en horas: ");
            productos.add(new Servicio(descripcion, precio, duracion));
            System.out.println("Servicio creado correctamente.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    @Override
    public void listar() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("Ingrese el ID del producto a modificar: ");
        for (Producto p : productos) {
            if (p.getId() == id) {
                String nuevaDesc = leerTexto("Nueva descripción: ");
                double nuevoPrecio = leerDouble("Nuevo precio base: ");
                p.setDescripcion(nuevaDesc);
                p.setPrecioBase(nuevoPrecio);

                if (p instanceof Articulo) {
                    int cambiar = leerEntero("¿Desea cambiar la categoría? (1 = Sí / 0 = No): ");
                    if (cambiar == 1) {
                        for (Categoria c : categorias) {
                            System.out.println(c.getId() + ") " + c.getNombre());
                        }
                        int idCat = leerEntero("Ingrese el nuevo ID de categoría: ");
                        for (Categoria c : categorias) {
                            if (c.getId() == idCat) {
                                ((Articulo) p).setCategoria(c);
                                break;
                            }
                        }
                    }
                }

                if (p instanceof Servicio) {
                    int cambiar = leerEntero("¿Desea cambiar la duración? (1 = Sí / 0 = No): ");
                    if (cambiar == 1) {
                        int nuevaDuracion = leerEntero("Nueva duración en horas: ");
                        ((Servicio) p).setDuracionHoras(nuevaDuracion);
                    }
                }

                System.out.println("Producto actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró un producto con ese ID.");
    }

    @Override
    public void eliminar() {
        int id = leerEntero("Ingrese el ID del producto a eliminar: ");
        boolean eliminado = productos.removeIf(p -> p.getId() == id);
        if (eliminado) {
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("No se encontró un producto con ese ID.");
        }
    }
}
