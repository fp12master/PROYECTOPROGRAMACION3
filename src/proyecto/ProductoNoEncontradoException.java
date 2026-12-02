package proyecto;

public class ProductoNoEncontradoException extends Exception {
    public ProductoNoEncontradoException(int id) {
        super("No existe el producto con id " + id);
    }
}