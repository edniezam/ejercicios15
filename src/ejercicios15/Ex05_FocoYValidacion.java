package ejercicios15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex05_FocoYValidacion extends JFrame {
    public Ex05_FocoYValidacion() {
        super("Ex05 - Foco y validación");
        setLayout(new FlowLayout());
        JTextField correo = new JTextField(18);
        correo.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { correo.selectAll(); }
            @Override public void focusLost(FocusEvent e) {
                String t = correo.getText();
                if (!t.contains("@")) {
                    JOptionPane.showMessageDialog(Ex05_FocoYValidacion.this, "Correo inválido");
                    SwingUtilities.invokeLater(correo::requestFocusInWindow);
                }
            }
        });
        add(new JLabel("Correo:"));
        add(correo);
        setSize(380, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex05_FocoYValidacion().setVisible(true));
    }
}
