package proyecto;

public class Producto {
    private int id;
    private String nombre;
    private String categoria;
    private int precio;
    private int stock;

    public Producto(int id, String nombre, String categoria, int precio, int stock) {
        if (nombre == null || nombre.trim().isEmpty()) {
            // Uso de throw: lanza excepcion si el nombre esta vacio
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio");
        }
        if (precio <= 0) {
            // Uso de throw: lanza excepcion si el precio no es positivo
            throw new IllegalArgumentException("El precio debe ser mayor que cero: " + precio);
        }
        if (stock < 0) {
            // Uso de throw: lanza excepcion si el stock inicial es negativo
            throw new IllegalArgumentException("El stock inicial no puede ser negativo: " + stock);
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public void vender(int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a vender debe ser mayor que cero: " + cantidad);
        }
        if (cantidad > stock) {
            throw new StockInsuficienteException(
                    "Stock insuficiente de " + nombre + ": disponible " + stock + ", solicitado " + cantidad,
                    cantidad - stock);
        }
        stock -= cantidad;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + categoria + ") | $" + precio + " | Stock: " + stock;
    }

    public String toJson() {
            return "{\"id\": " + id
                    + ", \"nombre\": \"" + nombre + "\""
                    + ", \"categoria\": \"" + categoria + "\""
                    + ", \"precio\": " + precio
                    + ", \"stock\": " + stock + "}";

    }
}