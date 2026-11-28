package laboratorio11.ejercicio2;

import java.util.List;

public interface EstrategiaDeDescuento { 
    // Método que cada estrategia implementará para calcular el descuento
    double aplicarDescuento(List<Producto> productos);
}
