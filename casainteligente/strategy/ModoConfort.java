package laboratorio11.casainteligente.strategy;

public class ModoConfort implements ModoClimatizacion {
    @Override
    public double calcularObjetivo(double temperaturaAmbiente) {
        // Mantenemos siempre una temperatura agradable sin importar el ambiente
        return 22;
    }

    @Override
    public String getNombre() {
        return "Confort";
    }
}
