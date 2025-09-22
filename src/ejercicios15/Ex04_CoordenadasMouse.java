package ejercicios15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex04_CoordenadasMouse extends JFrame {
    private final JLabel info = new JLabel("Mueve el mouse o haz clic...");
    public Ex04_CoordenadasMouse() {
        super("Ex04 - Mouse coords");
        setLayout(new FlowLayout());
        add(info);
        addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                info.setText("Clic en (" + e.getX() + ", " + e.getY() + ")");
            }
        });
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseMoved(MouseEvent e) {
                setTitle("Mouse en: " + e.getX() + ", " + e.getY());
            }
        });
        setSize(360, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex04_CoordenadasMouse().setVisible(true));
    }
}
