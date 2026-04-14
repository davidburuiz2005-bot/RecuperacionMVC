package controlador;

import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteControlador {
    private IMCLogica logica = new IMCLogica();
    // Guardamos en una lista en memoria en vez de la base de datos
    private List<Cliente> memoria = new ArrayList<>();

    public boolean registrar(String nombre, String edad, String peso, String altura){
        try {
            // Reemplazamos comas por puntos por si el usuario usa coma decimal
            int e = Integer.parseInt(edad.trim());
            double p = Double.parseDouble(peso.trim().replace(",", "."));
            double a = Double.parseDouble(altura.trim().replace(",", "."));

            // Validación estricta: No negativos y altura lógica
            if (e <= 0 || p <= 0 || a <= 0) return false;
            
            Cliente c = new Cliente(nombre, e, p, a);
            double imc = logica.calcular(p, a);
            c.setImc(imc);
            c.setNivel(logica.resultado(imc));

            // Guardar en la lista local
            memoria.add(c);
            return true; 
        } catch (Exception ex) {
            return false; // Aquí es donde salta tu mensaje de "Error"
        }
    }

    public List<Cliente> listar() {
        return memoria;
    }
}