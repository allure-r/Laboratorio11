package controller;

import command.AgregarProductoCommand;
import command.CalcularPromocionCommand;
import command.Command;
import command.ControlComandos;
import command.DesuscribirUsuarioCommand;
import command.NotificarUsuariosCommand;
import command.SuscribirUsuarioCommand;
import java.util.List;
import model.Producto;
import model.Tienda;
import model.observer.Notificador;
import model.observer.Usuario;
import model.strategy.CalculadoraPrecios;
import model.strategy.DescuentoDiez;
import model.strategy.DescuentoEspecial;
import model.strategy.EstrategiaDescuento;
import model.strategy.SinDescuento;
import view.TiendaView;

public class TiendaController { // Coordina las acciones entre la vista, los modelos y los comandos
    private final Tienda tienda; // Administra los productos
    private final Notificador notificador; // Gestiona los usuarios suscritos
    private final CalculadoraPrecios calculadora; // Aplica la estrategia seleccionada
    private final ControlComandos controlComandos; // Ejecuta los comandos
    private final TiendaView vista; // Presenta datos y recibe entradas

    public TiendaController(TiendaView vista) {
        this.vista = vista;
        this.tienda = new Tienda();
        this.notificador = new Notificador();
        this.calculadora = new CalculadoraPrecios();
        this.controlComandos = new ControlComandos();
    }

    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    suscribirUsuario();
                    break;
                case 3:
                    desuscribirUsuario();
                    break;
                case 4:
                    calcularPromocion();
                    break;
                case 5:
                    enviarNotificacion();
                    break;
                case 6:
                    vista.mostrarProductos(tienda.getProductos(), tienda.calcularSubtotal());
                    break;
                case 7:
                    vista.mostrarUsuarios(notificador.getUsuarios());
                    break;
                case 0:
                    vista.mostrarMensaje("Programa finalizado.");
                    break;
                default:
                    vista.mostrarError("Opción no válida.");
            }
            vista.mostrarMensaje("");
        } while (opcion != 0);
    }

    private void agregarProducto() {
        String nombre = vista.leerTexto("Nombre del producto: ");
        double precio = vista.leerDecimal("Precio unitario: S/ ");
        int cantidad = vista.leerEntero("Cantidad: ");
        if (nombre.isEmpty() || precio <= 0 || cantidad <= 0) {
            vista.mostrarError("Ingrese un nombre, precio y cantidad válidos.");
            return;
        }
        ejecutarComando(new AgregarProductoCommand(tienda, new Producto(nombre, precio, cantidad)));
        vista.mostrarMensaje("Producto agregado correctamente.");
    }

    private void suscribirUsuario() {
        String nombre = vista.leerTexto("Nombre del usuario: ");
        if (nombre.isEmpty()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        if (notificador.buscarUsuario(nombre) != null) {
            vista.mostrarError("Ese usuario ya está suscrito.");
            return;
        }
        ejecutarComando(new SuscribirUsuarioCommand(notificador, new Usuario(nombre)));
        vista.mostrarMensaje("Usuario suscrito correctamente.");
    }

    private void desuscribirUsuario() {
        String nombre = vista.leerTexto("Nombre del usuario a retirar: ");
        if (notificador.buscarUsuario(nombre) == null) {
            vista.mostrarError("No se encontró un usuario con ese nombre.");
            return;
        }
        ejecutarComando(new DesuscribirUsuarioCommand(notificador, nombre));
        vista.mostrarMensaje("Usuario eliminado de las suscripciones.");
    }

    private void calcularPromocion() {
        if (tienda.estaVacia()) {
            vista.mostrarError("Primero agregue uno o más productos.");
            return;
        }
        vista.mostrarProductos(tienda.getProductos(), tienda.calcularSubtotal());
        EstrategiaDescuento estrategia = obtenerEstrategia(vista.seleccionarEstrategia());
        if (estrategia == null) {
            vista.mostrarError("Estrategia no válida.");
            return;
        }
        CalcularPromocionCommand comando = new CalcularPromocionCommand(
                tienda, calculadora, estrategia, notificador);
        ejecutarComando(comando);
        vista.mostrarResultado(comando.getNombreEstrategia(), comando.getSubtotal(),
                comando.getAhorro(), comando.getTotal());
        if (!notificador.estaVacio()) {
            vista.mostrarNotificaciones(notificador.getUsuarios());
        }
    }

    private EstrategiaDescuento obtenerEstrategia(int opcion) {
        switch (opcion) {
            case 1:
                return new SinDescuento();
            case 2:
                return new DescuentoDiez();
            case 3:
                return new DescuentoEspecial();
            default:
                return null;
        }
    }

    private void enviarNotificacion() {
        if (notificador.estaVacio()) {
            vista.mostrarError("No hay usuarios suscritos.");
            return;
        }
        String mensaje = vista.leerTexto("Mensaje de la notificación: ");
        if (mensaje.isEmpty()) {
            vista.mostrarError("El mensaje no puede estar vacío.");
            return;
        }
        ejecutarComando(new NotificarUsuariosCommand(notificador, mensaje));
        List<Usuario> usuarios = notificador.getUsuarios();
        vista.mostrarMensaje("Notificación enviada.");
        vista.mostrarNotificaciones(usuarios);
    }

    private void ejecutarComando(Command comando) { // Envía el comando al invocador
        controlComandos.setCommand(comando);
        controlComandos.pressButton();
    }
}
