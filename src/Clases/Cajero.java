package Clases;

import javax.swing.JOptionPane;

public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public void recibirPedido(Cliente cliente) {
        JOptionPane.showMessageDialog(null,
                "El cajero " + nombre + " recibió el pedido de " + cliente.getNombre() + ".");
    }

    public void enviarACocina(Pedido pedido, Cocina cocina) {
        JOptionPane.showMessageDialog(null,
                "El cajero " + nombre + " envía el pedido a cocina.");

        cocina.prepararPedido(pedido);
    }

    public void notificarCliente(Cliente cliente, Pedido pedido) {
        JOptionPane.showMessageDialog(null,
                "El cajero " + nombre + " notifica a " + cliente.getNombre()
                        + " que su pedido está: " + pedido.getEstado());
    }
}
