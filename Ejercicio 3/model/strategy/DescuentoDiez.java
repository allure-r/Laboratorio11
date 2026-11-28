package model.strategy;

public class DescuentoDiez implements EstrategiaDescuento {
    @Override
    public double aplicarDescuento(double precio) {
        return precio * 0.9;
    }

    @Override
    public String getNombre() {
        return "Descuento del 10%";
    }
}
