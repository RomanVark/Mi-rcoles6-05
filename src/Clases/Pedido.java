package Clases;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<Producto> productos;
    private String estado;

    public Pedido() {
        productos = new ArrayList<>();
        estado = "Creado";
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
    }

    public String getEstado() {
        return estado;
    }

    public String mostrarPedido() {
        String texto = "--- Detalle del Pedido ---\n";
        double total = 0;

        for (Producto producto : productos) {
            texto += producto.mostrarProducto() + "\n";
            total += producto.getPrecio();
        }

        texto += "\nTotal: C$" + total;
        texto += "\nEstado actual: " + estado;

        return texto;
    }
}
