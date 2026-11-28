package command;

import model.observer.Notificador;

public class DesuscribirUsuarioCommand implements Command {
    private final Notificador notificador;
    private final String nombre;

    public DesuscribirUsuarioCommand(Notificador notificador, String nombre) {
        this.notificador = notificador;
        this.nombre = nombre;
    }

    @Override
    public void execute() {
        notificador.detach(nombre);
    }
}
