package model.strategy;

public class DescuentoEspecial implements EstrategiaDescuento {
    @Override
    public double aplicarDescuento(double precio) {
        return precio * 0.8;
    }

    @Override
    public String getNombre() {
        return "Descuento especial del 20%";
    }
}
