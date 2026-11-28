package command;

import model.observer.Notificador;
import model.observer.Usuario;

public class SuscribirUsuarioCommand implements Command {
    private final Notificador notificador;
    private final Usuario usuario;

    public SuscribirUsuarioCommand(Notificador notificador, Usuario usuario) {
        this.notificador = notificador;
        this.usuario = usuario;
    }

    @Override
    public void execute() {
        notificador.attach(usuario);
    }
}
