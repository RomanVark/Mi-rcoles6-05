package Clases;

import javax.swing.JOptionPane;

public class Cocina {

    public void prepararPedido(Pedido pedido) {
        JOptionPane.showMessageDialog(null, "La cocina recibió el pedido.");

        pedido.cambiarEstado("En preparación");

        JOptionPane.showMessageDialog(null, "La cocina está preparando el pedido...");

        pedido.cambiarEstado("Listo");

        JOptionPane.showMessageDialog(null, "La cocina terminó el pedido.");
    }
}
