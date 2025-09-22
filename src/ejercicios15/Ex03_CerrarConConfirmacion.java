package ejercicios15;

import javax.swing.*;
import java.awt.event.*;

public class Ex03_CerrarConConfirmacion extends JFrame {
    public Ex03_CerrarConConfirmacion() {
        super("Ex03 - Confirmar cierre");
        setSize(340, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                int r = JOptionPane.showConfirmDialog(Ex03_CerrarConConfirmacion.this,
                        "¿Deseas salir?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) System.exit(0);
            }
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex03_CerrarConConfirmacion().setVisible(true));
    }
}
