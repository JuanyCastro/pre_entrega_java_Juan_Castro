package app;

public class Articulo extends Producto {

    private Categoria categoria;

    public Articulo(String descripcion, double precioBase, Categoria categoria) {
        super(descripcion, precioBase);
        this.categoria = categoria;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public double calcularDesc() {
        return getPrecioBase() * 0.90;
    }

    @Override
    public String toString() {
        String nombreCategoria = "Sin categoría";
        if (categoria != null) {
            nombreCategoria = categoria.getNombre();
        }
        return "Articulo{" +
               "id=" + getId() +
               ", descripcion='" + getDescripcion() + '\'' +
               ", precioBase=" + getPrecioBase() +
               ", categoria=" + nombreCategoria +
               '}';
    }
}

