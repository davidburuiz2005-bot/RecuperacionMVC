package vista;

import controlador.ClienteControlador;
import javax.swing.*;
import java.awt.*;

public class FormView extends JFrame {
    private JTextField n, e, p, a;
    private ClienteControlador ctrl;
    private ListView lista;
    private AcercaDeView infoView = new AcercaDeView();

    public FormView(){
        setTitle("Registro IMC");
        setSize(300, 250);
        setLayout(new GridLayout(6, 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Nombre")); n = new JTextField(); add(n);
        add(new JLabel("Edad")); e = new JTextField(); add(e);
        add(new JLabel("Peso (kg)")); p = new JTextField(); add(p);
        add(new JLabel("Altura (m)")); a = new JTextField(); add(a);

        JButton g = new JButton("Guardar");
        JButton v = new JButton("Ver Lista");
        JButton i = new JButton("Acerca de");

        add(g); add(v);
        add(new JLabel("")); add(i);

        g.addActionListener(ev -> guardar());
        v.addActionListener(ev -> lista.setVisible(true));
        i.addActionListener(ev -> infoView.setVisible(true));
    }

    public void setControlador(ClienteControlador c){ this.ctrl = c; }
    public void setListaView(ListView l){ this.lista = l; }

    private void guardar(){
        boolean ok = ctrl.registrar(n.getText(), e.getText(), p.getText(), a.getText());
        if(ok) JOptionPane.showMessageDialog(this, "Registro exitoso");
        else JOptionPane.showMessageDialog(this, "Error: Datos inválidos o negativos", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
