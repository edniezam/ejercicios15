package ejercicios15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ex06_ComandosDeAccion extends JFrame implements ActionListener {
    public Ex06_ComandosDeAccion() {
        super("Ex06 - ActionCommand");
        setLayout(new FlowLayout());
        JButton crear = new JButton("Crear");
        JButton editar = new JButton("Editar");
        JButton borrar = new JButton("Borrar");
        crear.setActionCommand("CREAR");
        editar.setActionCommand("EDITAR");
        borrar.setActionCommand("BORRAR");
        crear.addActionListener(this);
        editar.addActionListener(this);
        borrar.addActionListener(this);
        add(crear); add(editar); add(borrar);
        setSize(400, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    @Override public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "CREAR": JOptionPane.showMessageDialog(this, "Creando..."); break;
            case "EDITAR": JOptionPane.showMessageDialog(this, "Editando..."); break;
            case "BORRAR": JOptionPane.showMessageDialog(this, "Borrando..."); break;
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex06_ComandosDeAccion().setVisible(true));
    }
}
