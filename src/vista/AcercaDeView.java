package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AcercaDeView extends JFrame implements ActionListener {
	
	private JButton btnCerrar;
    public AcercaDeView() {
        setTitle("Información del Desarrollador");
        setSize(350, 250);
        setLayout(new GridLayout(5, 1));
        setLocationRelativeTo(null);

        add(new JLabel(" Nombre: David", SwingConstants.CENTER));
        add(new JLabel(" Programa: ADSO", SwingConstants.CENTER));
        add(new JLabel(" Fecha: Abril 2026", SwingConstants.CENTER));
        add(new JLabel("<html><center>Descripción: App MVC para registro y cálculo de IMC.</center></html>", SwingConstants.CENTER));

        btnCerrar = new JButton("Cerrar");
        add(btnCerrar);
        btnCerrar.addActionListener(this);
        
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == btnCerrar) {
			setVisible(false);
		}
		
	}
}