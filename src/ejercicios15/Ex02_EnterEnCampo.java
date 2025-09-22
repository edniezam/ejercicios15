package ejercicios15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex02_EnterEnCampo extends JFrame {
    public Ex02_EnterEnCampo() {
        super("Ex02 - ENTER en JTextField");
        setLayout(new FlowLayout());
        JTextField campo = new JTextField(15);
        campo.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    System.out.println("Ingresado: " + campo.getText());
                }
            }
        });
        add(new JLabel("Nombre:"));
        add(campo);
        setSize(360, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        SwingUtilities.invokeLater(campo::requestFocusInWindow);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex02_EnterEnCampo().setVisible(true));
    }
}
