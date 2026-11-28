package command;

import model.observer.Notificador;

public class NotificarUsuariosCommand implements Command {
    private final Notificador notificador;
    private final String mensaje;

    public NotificarUsuariosCommand(Notificador notificador, String mensaje) {
        this.notificador = notificador;
        this.mensaje = mensaje;
    }

    @Override
    public void execute() {
        notificador.notifyObservers(mensaje);
    }
}
