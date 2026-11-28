package laboratorio11.ejercicio2;

import java.util.List;

public class CalculadoraDePrecios {
    private EstrategiaDeDescuento descuentoEstrategia;
    // Método que nos permite seleccionar la estrategia de descuento que se utilizará
    public void setDescuentoEstrategia(EstrategiaDeDescuento descuentoEstrategia) {
        this.descuentoEstrategia = descuentoEstrategia;
    }
    // Calculamos el precio final utilizando la estrategia seleccionada
    public double calcularPrecio(List<Producto> productos) {
        // Verificamos que se haya seleccionado una estrategia
        if (descuentoEstrategia == null) {
            throw new IllegalStateException("No se ha seleccionado una estrategia de descuento");
        }
        // Delegamos el cálculo a la estrategia seleccionada
        return descuentoEstrategia.aplicarDescuento(productos);
    }
    // Calculamos el precio original de todos los productos
    public double calcularTotalOriginal(List<Producto> productos) {
        double total = 0;
        // Sumamos los precios sin aplicar ningún descuento
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }
    // Calculamos cuánto dinero se ha descontado
    public double calcularDescuento(List<Producto> productos) {
        // Obtenemos el total original y el precio después del descuento
        double totalOriginal = calcularTotalOriginal(productos);
        double totalFinal = calcularPrecio(productos);
        // Retornamos la diferencia entre ambos totales
        return totalOriginal - totalFinal;
    }
}
