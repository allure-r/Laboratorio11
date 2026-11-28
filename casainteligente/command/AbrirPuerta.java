package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.modelo.Puerta;

public class AbrirPuerta implements Comando {
    private Puerta puerta;
    // Constructor que recibe la puerta que se va a abrir
    public AbrirPuerta(Puerta puerta) {
        this.puerta = puerta;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la puerta no esté abierta
        if (puerta.isAbierta()) {
            System.out.println("La puerta ya se encuentra abierta");
            return false;
        }
        puerta.setAbierta(true);
        System.out.println("Puerta abierta: " + puerta.getNombre());
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción cerrando la puerta
        puerta.setAbierta(false);
        System.out.println("Se deshizo: puerta cerrada (" + puerta.getNombre() + ")");
    }
    @Override
    public String getDescripcion() {
        return "Abrir " + puerta.getNombre();
    }
}
