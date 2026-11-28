package laboratorio11.casainteligente.command;

import laboratorio11.casainteligente.modelo.Luz;

// Implementamos el comando encargado de apagar una luz
public class ApagarLuz implements Comando {
    // Guardamos la luz sobre la que se ejecutará el comando
    private Luz luz;
    // Constructor que recibe la luz que se va a apagar
    public ApagarLuz(Luz luz) {
        this.luz = luz;
    }
    @Override
    public boolean ejecutar() {
        // Verificamos que la luz no esté apagada
        if (!luz.isEncendida()) {
            // Mostramos un mensaje indicando que la luz ya estaba apagada
            System.out.println("La luz ya se encuentra apagada");
            // Indicamos que no se pudo ejecutar el comando
            return false;
        }
        // Apagamos la luz
        luz.setEncendida(false);
        // Mostramos un mensaje confirmando que la luz fue apagada
        System.out.println("Luz apagada: " + luz.getNombre());
        // Indicamos que el comando se ejecutó correctamente
        return true;
    }
    @Override
    public void deshacer() {
        // Revertimos la acción encendiendo nuevamente la luz
        luz.setEncendida(true);
        // Mostramos un mensaje indicando que se deshizo la acción
        System.out.println("Se deshizo: luz encendida (" + luz.getNombre() + ")");
    }
    @Override
    public String getDescripcion() {
        // Retornamos la descripción del comando
        return "Apagar " + luz.getNombre();
    }
}