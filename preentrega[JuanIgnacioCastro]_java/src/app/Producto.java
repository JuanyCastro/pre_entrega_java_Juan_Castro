package app;

public abstract class Producto implements Vendible {

    private int id;
    private String descripcion;
    private double precioBase;

    private static int contador = 1;

    public Producto(String descripcion, double precioBase) {
        this.id = contador++;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    @Override
    public abstract double calcularDesc();

    @Override
    public String toString() {
        return "Producto{" +
               "id=" + id +
               ", descripcion='" + descripcion + '\'' +
               ", precioBase=" + precioBase +
               '}';
    }
}
