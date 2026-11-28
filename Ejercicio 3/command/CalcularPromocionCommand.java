package command;

import model.Tienda;
import model.observer.Notificador;
import model.strategy.CalculadoraPrecios;
import model.strategy.EstrategiaDescuento;

public class CalcularPromocionCommand implements Command {
    private final Tienda tienda;
    private final CalculadoraPrecios calculadora;
    private final EstrategiaDescuento estrategia;
    private final Notificador notificador;
    private double subtotal;
    private double total;

    public CalcularPromocionCommand(Tienda tienda, CalculadoraPrecios calculadora,
            EstrategiaDescuento estrategia, Notificador notificador) {
        this.tienda = tienda;
        this.calculadora = calculadora;
        this.estrategia = estrategia;
        this.notificador = notificador;
    }

    @Override
    public void execute() {
        subtotal = tienda.calcularSubtotal();
        calculadora.setEstrategia(estrategia);
        total = calculadora.calcularPrecio(subtotal);
        String mensaje = "Se aplicó " + estrategia.getNombre()
                + ". Total de compra: S/ " + String.format("%.2f", total);
        notificador.notifyObservers(mensaje);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTotal() {
        return total;
    }

    public double getAhorro() {
        return subtotal - total;
    }

    public String getNombreEstrategia() {
        return estrategia.getNombre();
    }
}
