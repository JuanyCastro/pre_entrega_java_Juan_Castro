package app;

import java.util.ArrayList;

public class Pedido {

    private int id;
    private ArrayList<LineaPedido> lineas;
    private static int contador = 1;

    public Pedido() {
        this.id = contador++;
        this.lineas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public ArrayList<LineaPedido> getLineas() {
        return lineas;
    }

    public void agregarLinea(Producto producto, int cantidad) {
        lineas.add(new LineaPedido(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido l : lineas) {
            total += l.calcularSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido ").append(id).append(":\n");
        for (LineaPedido l : lineas) {
            sb.append("  ").append(l).append("\n");
        }
        sb.append("Total: ").append(calcularTotal());
        return sb.toString();
    }
}

