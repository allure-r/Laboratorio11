package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.modelo.Luz;

public class EncenderLuz implements Comando {
    private Luz luz;
    // Constructor que recibe la luz que se va a encender
    public EncenderLuz(Luz luz) {
        this.luz = luz;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la luz no esté encendida
        if (luz.isEncendida()) {
            System.out.println("La luz ya se encuentra encendida");
            return false;
        }
        luz.setEncendida(true);
        System.out.println("Luz encendida: " + luz.getNombre());
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción apagando la luz
        luz.setEncendida(false);
        System.out.println("Se deshizo: luz apagada (" + luz.getNombre() + ")");
    }
    @Override
    public String getDescripcion() {
        return "Encender " + luz.getNombre();
    }
}
