package model.strategy;

public class SinDescuento implements EstrategiaDescuento {
    @Override
    public double aplicarDescuento(double precio) {
        return precio;
    }

    @Override
    public String getNombre() {
        return "Sin descuento";
    }
}
