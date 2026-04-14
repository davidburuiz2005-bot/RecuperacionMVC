package controlador;

import vista.*;

public class RelacionesApp {
    public RelacionesApp(){
        ClienteControlador ctrl = new ClienteControlador();
        FormView f = new FormView();
        ListView l = new ListView();

        f.setControlador(ctrl);
        l.setControlador(ctrl);
        f.setListaView(l);

        f.setVisible(true);
    }
}