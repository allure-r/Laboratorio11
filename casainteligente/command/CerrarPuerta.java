package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.modelo.Puerta;

public class CerrarPuerta implements Comando {
    private Puerta puerta;
    // Constructor que recibe la puerta que se va a cerrar
    public CerrarPuerta(Puerta puerta) {
        this.puerta = puerta;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la puerta no esté cerrada
        if (!puerta.isAbierta()) {
            System.out.println("La puerta ya se encuentra cerrada");
            return false;
        }
        puerta.setAbierta(false);
        System.out.println("Puerta cerrada: " + puerta.getNombre());
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción abriendo la puerta
        puerta.setAbierta(true);
        System.out.println("Se deshizo: puerta abierta (" + puerta.getNombre() + ")");
    }
    @Override
    public String getDescripcion() {
        return "Cerrar " + puerta.getNombre();
    }
}
