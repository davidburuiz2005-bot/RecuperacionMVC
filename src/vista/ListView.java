package vista;

import controlador.ClienteControlador;
import modelo.Cliente;
import javax.swing.*;
import java.util.List;

public class ListView extends JFrame {
    private JTextArea area;
    private ClienteControlador ctrl;

    public ListView(){
        setTitle("Historial de Consultas");
        setSize(400, 300);
        area = new JTextArea();
        area.setEditable(false);
        add(new JScrollPane(area));
        JButton b = new JButton("Cargar Datos");
        add(b, "South");
        b.addActionListener(e -> cargar());
    }

    public void setControlador(ClienteControlador c){ this.ctrl = c; }

    private void cargar(){
        List<Cliente> lista = ctrl.listar();
        area.setText("");
        for(Cliente c: lista){
            area.append("Nombre: " + c.getNombre() + " | IMC: " + String.format("%.2f", c.getImc()) + " | Estado: " + c.getNivel() + "\n");
        }
    }
}
