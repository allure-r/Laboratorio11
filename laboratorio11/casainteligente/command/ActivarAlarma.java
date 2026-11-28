package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.observer.Alarma;

public class ActivarAlarma implements Comando {
    private Alarma alarma;
    // Constructor que recibe la alarma que se va a activar
    public ActivarAlarma(Alarma alarma) {
        this.alarma = alarma;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la alarma no esté armada
        if (alarma.isArmada()) {
            System.out.println("La alarma ya se encuentra activada");
            return false;
        }
        alarma.setArmada(true);
        System.out.println("Alarma activada (politica: " + alarma.getPolitica().getNombre() + ")");
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción desactivando la alarma
        alarma.setArmada(false);
        System.out.println("Se deshizo: alarma desactivada");
    }
    @Override
    public String getDescripcion() {
        return "Activar alarma";
    }
}
