package ejercicios15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex01_BotonAction extends JFrame {
    public Ex01_BotonAction() {
        super("Ex01 - ActionEvent en JButton");
        setLayout(new FlowLayout());
        JButton guardar = new JButton("Guardar");
        guardar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Ex01_BotonAction.this, "Datos guardados.");
            }
        });
        add(guardar);
        setSize(320, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex01_BotonAction().setVisible(true));
    }
}
