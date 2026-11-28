package view;

import java.util.List;
import model.Producto;
import model.observer.Usuario;

public interface TiendaView {
    void mostrarMenu();
    int leerOpcion();
    String leerTexto(String mensaje);
    int leerEntero(String mensaje);
    double leerDecimal(String mensaje);
    int seleccionarEstrategia();
    void mostrarProductos(List<Producto> productos, double subtotal);
    void mostrarUsuarios(List<Usuario> usuarios);
    void mostrarResultado(String estrategia, double subtotal, double ahorro, double total);
    void mostrarNotificaciones(List<Usuario> usuarios);
    void mostrarMensaje(String mensaje);
    void mostrarError(String mensaje);
}
