package laboratorio11.casainteligente.command;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// Gestionamos la ejecución, el historial, el deshacer y el rehacer de los comandos
public class GestorComandos {
    // Almacenamos los comandos que se han ejecutado correctamente
    private Deque<Comando> historial;
    // Almacenamos los comandos que se han deshecho y pueden volver a ejecutarse
    private Deque<Comando> rehacer;
    // Constructor que inicializa las pilas de historial y de rehacer
    public GestorComandos() {
        historial = new ArrayDeque<>();
        rehacer = new ArrayDeque<>();
    }
    // Ejecuta un comando y lo guarda en el historial si realizó cambios
    public void ejecutarComando(Comando comando) {
        // Verificamos que exista un comando
        if (comando == null) {
            System.out.println("No se ha seleccionado ninguna operación");
            return;
        }
        // Ejecutamos el comando y verificamos si realizó algún cambio
        if (comando.ejecutar()) {
            // Guardamos el comando en el historial
            historial.push(comando);
            // Una nueva acción invalida las acciones que se podían rehacer
            rehacer.clear();
        }
    }
    // Deshace el último comando ejecutado
    public void deshacerUltimo() {
        // Verificamos que existan comandos en el historial
        if (historial.isEmpty()) {
            System.out.println("No hay operaciones para deshacer");
            return;
        }
        // Retiramos el último comando ejecutado del historial
        Comando comando = historial.pop();
        // Revertimos los cambios realizados por el comando
        comando.deshacer();
        // Guardamos el comando en la pila de rehacer
        rehacer.push(comando);
    }
    // Vuelve a ejecutar el último comando deshecho
    public void rehacerUltimo() {
        // Verificamos que existan comandos para rehacer
        if (rehacer.isEmpty()) {
            System.out.println("No hay operaciones para rehacer");
            return;
        }
        // Recuperamos el último comando que se deshizo
        Comando comando = rehacer.pop();
        // Ejecutamos nuevamente el comando
        if (comando.ejecutar()) {
            // Si realizó cambios, lo guardamos nuevamente en el historial
            historial.push(comando);
        }
    }
    // Retornamos las descripciones del historial, de la más reciente a la más antigua
    public List<String> getHistorial() {
        // Creamos una lista para almacenar las descripciones de los comandos
        List<String> descripciones = new ArrayList<>();
        // Recorremos los comandos almacenados en el historial
        for (Comando comando : historial) {
            // Agregamos la descripción de cada comando a la lista
            descripciones.add(comando.getDescripcion());
        }
        // Retornamos la lista de descripciones
        return descripciones;
    }
}