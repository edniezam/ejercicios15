package ejercicios15;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

// Evento personalizado: cuando el texto supera cierta longitud
class TextoLargoEvent {
    private final String contenido;
    public TextoLargoEvent(String contenido) { this.contenido = contenido; }
    public String getContenido() { return contenido; }
}

interface TextoLargoListener {
    void textoExcedeLongitud(TextoLargoEvent e);
}

class MonitorTexto {
    private final List<TextoLargoListener> listeners = new ArrayList<>();
    private int limite = 10;
    public void setLimite(int n) { this.limite = n; }
    public void addTextoLargoListener(TextoLargoListener l) { listeners.add(l); }
    public void procesar(String s) {
        if (s != null && s.length() > limite) {
            TextoLargoEvent ev = new TextoLargoEvent(s);
            for (TextoLargoListener l: listeners) l.textoExcedeLongitud(ev);
        }
    }
}

public class Ex08_EventoPersonalizado extends JFrame {
    public Ex08_EventoPersonalizado() {
        super("Ex08 - Evento personalizado");
        JTextField campo = new JTextField(18);
        JButton validar = new JButton("Validar");
        MonitorTexto monitor = new MonitorTexto();
        monitor.setLimite(12);
        monitor.addTextoLargoListener(e -> JOptionPane.showMessageDialog(this,
                "Texto demasiado largo: " + e.getContenido().length() + " caracteres"));
        validar.addActionListener(e -> monitor.procesar(campo.getText()));
        JPanel p = new JPanel(); p.add(new JLabel("Texto:")); p.add(campo); p.add(validar);
        add(p);
        setSize(420, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ex08_EventoPersonalizado().setVisible(true));
    }
}
