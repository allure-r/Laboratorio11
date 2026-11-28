package laboratorio11.casainteligente.strategy;

public class ModoAhorro implements ModoClimatizacion {
    @Override
    public double calcularObjetivo(double temperaturaAmbiente) {
        // Con mucho calor enfriamos lo mínimo posible
        if (temperaturaAmbiente >= 27) {
            return 26;
        }
        // Con mucho frío calentamos lo mínimo posible
        if (temperaturaAmbiente <= 17) {
            return 18;
        }
        // En condiciones normales usamos una temperatura moderada
        return 21;
    }

    @Override
    public String getNombre() {
        return "Ahorro";
    }
}
