package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.observer.Alarma;

public class DesactivarAlarma implements Comando {
    private Alarma alarma;
    // Constructor que recibe la alarma que se va a desactivar
    public DesactivarAlarma(Alarma alarma) {
        this.alarma = alarma;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la alarma esté armada
        if (!alarma.isArmada()) {
            System.out.println("La alarma ya se encuentra desactivada");
            return false;
        }
        alarma.setArmada(false);
        System.out.println("Alarma desactivada");
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción activando la alarma
        alarma.setArmada(true);
        System.out.println("Se deshizo: alarma activada");
    }

    @Override
    public String getDescripcion() {
        return "Desactivar alarma";
    }
}
