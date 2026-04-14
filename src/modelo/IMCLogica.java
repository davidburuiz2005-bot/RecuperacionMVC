package modelo;

public class IMCLogica {
    public double calcular(double peso, double altura){
        return peso / (altura * altura);
    }

    public String resultado(double imc){
        if(imc < 18.5) return "Bajo peso";
        if(imc < 25) return "Normal";
        if(imc < 30) return "Sobrepeso";
        return "Obesidad";
    }
}