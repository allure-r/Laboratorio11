package laboratorio11.casainteligente.strategy;

public interface ModoClimatizacion {
    // Método que cada modo implementará para calcular la temperatura objetivo
    double calcularObjetivo(double temperaturaAmbiente);
    // Método que retorna el nombre del modo
    String getNombre();
}
