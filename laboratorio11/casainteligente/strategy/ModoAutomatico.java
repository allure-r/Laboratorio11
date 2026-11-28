package laboratorio11.casainteligente.strategy;

public class ModoAutomatico implements ModoClimatizacion {
    @Override
    public double calcularObjetivo(double temperaturaAmbiente) {
        // Si hace frío calentamos más que lo normal
        if (temperaturaAmbiente < 18) {
            return 23;
        }
        // Si hace calor enfriamos más que lo normal
        if (temperaturaAmbiente > 25) {
            return 21;
        }
        // En condiciones normales usamos la temperatura estándar
        return 22;
    }

    @Override
    public String getNombre() {
        return "Automático";
    }
}
