package kilometros.cliente;

import kilometros.cliente.vistas.VentanaPrincipal;

public class Principal {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
