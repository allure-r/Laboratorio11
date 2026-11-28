package laboratorio11.casainteligente.command;

import java.util.ArrayList;
import java.util.List;

// Implementamos un comando compuesto que permite ejecutar varias acciones como una sola escena
public class EscenaComando implements Comando {
    private String nombre;
    private List<Comando> comandos;
    private List<Comando> ejecutados;
    // Constructor que recibe el nombre de la escena y los comandos que la componen
    public EscenaComando(String nombre, List<Comando> comandos) {
        this.nombre = nombre;
        this.comandos = comandos;
        this.ejecutados = new ArrayList<>();
    }
    @Override
    public boolean ejecutar() {
        // Limpiamos la lista de comandos ejecutados anteriormente
        ejecutados.clear();
        // Mostramos el nombre de la escena que se va a ejecutar
        System.out.println("\nEjecutando escena: " + nombre);
        // Recorremos los comandos que forman parte de la escena
        for (Comando comando : comandos) {
            // Ejecutamos cada comando y guardamos solo los que realizaron cambios
            if (comando.ejecutar()) {
                // Registramos el comando para poder deshacer su acción posteriormente
                ejecutados.add(comando);
            }
        }
        // Retornamos true si al menos un comando realizó algún cambio
        return !ejecutados.isEmpty();
    }
    @Override
    public void deshacer() {
        // Mostramos el nombre de la escena que se va a deshacer
        System.out.println("\nDeshaciendo escena: " + nombre);
        // Revertimos los comandos en orden inverso al que se ejecutaron
        for (int i = ejecutados.size() - 1; i >= 0; i--) {
            // Deshacemos la acción del comando correspondiente
            ejecutados.get(i).deshacer();
        }
    }
    @Override
    public String getDescripcion() {
        // Retornamos el nombre de la escena y la cantidad de acciones que contiene
        return "Escena \"" + nombre + "\" (" + comandos.size() + " acciones)";
    }
}