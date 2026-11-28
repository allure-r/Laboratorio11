package command;

import model.Producto;
import model.Tienda;

public class AgregarProductoCommand implements Command {
    private final Tienda tienda;
    private final Producto producto;

    public AgregarProductoCommand(Tienda tienda, Producto producto) {
        this.tienda = tienda;
        this.producto = producto;
    }

    @Override
    public void execute() {
        tienda.agregarProducto(producto);
    }
}
