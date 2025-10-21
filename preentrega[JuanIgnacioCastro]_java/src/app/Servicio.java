package app;

public class Servicio extends Producto {

    private int duracionHoras;

    public Servicio(String descripcion, double precioBase, int duracionHoras) {
        super(descripcion, precioBase);
        this.duracionHoras = duracionHoras;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public double calcularDesc() {
        return getPrecioBase() * 0.80;
    }

    @Override
    public String toString() {
        return "Servicio{" +
               "id=" + getId() +
               ", descripcion='" + getDescripcion() + '\'' +
               ", precioBase=" + getPrecioBase() +
               ", duracionHoras=" + duracionHoras +
               '}';
    }
}

