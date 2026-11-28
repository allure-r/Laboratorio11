package laboratorio11.casainteligente.command;

public interface Comando {
    // Método que permite ejecutar una acción; retorna true si realizó algún cambio
    boolean ejecutar();
    // Método que permite revertir la acción ejecutada
    void deshacer();
    // Método que retorna una descripción de la acción para el historial
    String getDescripcion();
}
