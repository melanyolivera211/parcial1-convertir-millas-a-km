package kilometros;

import kilometros.vistas.VentanaPrincipal;

public class Principal {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
