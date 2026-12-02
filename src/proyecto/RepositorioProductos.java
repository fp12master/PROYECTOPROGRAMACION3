package proyecto;

import java.util.List;

public class RepositorioProductos {
    private List<Producto> productos = List.of(
            new Producto(1, "Teclado Mecanico", "Perifericos", 45, 10),
            new Producto(2, "Mouse Inalambrico", "Perifericos", 25, 18),
            new Producto(3, "Monitor 24 Pulgadas", "Pantallas", 160, 6));

    public String listarJson() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < productos.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(productos.get(i).toJson());
        }
        return sb.append("]").toString();
    }

    public Producto buscar(String idTexto) throws ProductoNoEncontradoException {
        int id;
        try {
            id = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El id debe ser un numero entero: " + idTexto);
        }
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException(id);
    }
}