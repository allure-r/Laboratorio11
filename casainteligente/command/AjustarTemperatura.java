package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.modelo.Termostato;

public class AjustarTemperatura implements Comando {
    private Termostato termostato;
    private double nuevaTemperatura;
    private double temperaturaAnterior;
    // Constructor que recibe el termostato y la nueva temperatura
    public AjustarTemperatura(Termostato termostato, double nuevaTemperatura) {
        this.termostato = termostato;
        this.nuevaTemperatura = nuevaTemperatura;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la temperatura sea distinta a la actual
        if (termostato.getTemperatura() == nuevaTemperatura) {
            System.out.println("El termostato ya se encuentra en esa temperatura");
            return false;
        }
        // Guardamos la temperatura anterior para poder deshacer
        temperaturaAnterior = termostato.getTemperatura();
        termostato.setTemperatura(nuevaTemperatura);
        System.out.println("Termostato ajustado a " + String.format("%.1f", nuevaTemperatura) + " °C");
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción restaurando la temperatura anterior
        termostato.setTemperatura(temperaturaAnterior);
        System.out.println("Se deshizo: termostato en " + String.format("%.1f", temperaturaAnterior) + " °C");
    }
    @Override
    public String getDescripcion() {
        return "Ajustar termostato a " + String.format("%.1f", nuevaTemperatura) + " °C";
    }
}
