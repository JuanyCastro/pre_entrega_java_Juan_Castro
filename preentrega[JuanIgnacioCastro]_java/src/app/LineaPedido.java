package app;

public class LineaPedido {

    private Producto producto;
    private int cantidad;

    public LineaPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.calcularDesc() * cantidad;
    }

    @Override
    public String toString() {
        return producto.getDescripcion() + " x" + cantidad +
               " -> $" + calcularSubtotal();
    }
}

