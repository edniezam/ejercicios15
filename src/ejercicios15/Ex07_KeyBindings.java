package ejercicios15;

import javax.swing.*;
import java.awt.event.*;
import javax.swing.KeyStroke;

public class Ex07_KeyBindings extends JFrame {
    public Ex07_KeyBindings() {
        super("Ex07 - Key Bindings");
        setSize(360, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JLabel lbl = new JLabel("Usa ENTER (OK) y ESC (Salir)", SwingConstants.CENTER);
        add(lbl);

        JRootPane root = getRootPane();
        // ENTER -> acción OK
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("ENTER"), "ok");
        root.getActionMap().put("ok", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Ex07_KeyBindings.this, "OK!");
            }
        });
        // ESC -> salir
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("ESCAPE"), "salir");
        root.getActionMap().put("salir", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex07_KeyBindings().setVisible(true));
    }
}
