package proyecto;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TiendaGUI {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();
        inventario.add(new Producto(1, "Teclado Mecanico", "Perifericos", 45, 10));
        inventario.add(new Producto(2, "Mouse Inalambrico", "Perifericos", 25, 15));
        int siguienteId = 3;

        String[] menu = { "Registrar producto", "Vender producto", "Eliminar producto", "Ver inventario", "Salir" };
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null,
                    "Seleccione una opcion del sistema:", "Inventario Tienda",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, menu, menu[0]);

            // Bloque try-catch principal: atrapa cancelaciones y reglas de negocio incumplidas
            try {
                if (opcion == 0) {
                    // PUNTO DE ENTRADA 1: Registrar producto (texto, lista desplegable y numeros validados)
                    String nombre = Entrada.leerTexto("Nombre del producto:");
                    String[] categorias = { "Perifericos", "Computadoras", "Accesorios" };
                    Object catElegida = JOptionPane.showInputDialog(null,
                            "Seleccione la categoria:", "Categoria",
                            JOptionPane.QUESTION_MESSAGE, null, categorias, categorias[0]);
                    if (catElegida == null) {
                        continue;
                    }
                    int precio = Entrada.leerEntero("Precio unitario ($1 a $5000):", 1, 5000);
                    int stock = Entrada.leerEntero("Cantidad inicial en stock (0 a 500):", 0, 500);

                    Producto nuevo = new Producto(siguienteId++, nombre, catElegida.toString(), precio, stock);
                    inventario.add(nuevo);
                    JOptionPane.showMessageDialog(null,
                            "Producto registrado:\n" + nuevo,
                            "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);

                } else if (opcion == 1) {
                    // PUNTO DE ENTRADA 2: Vender producto seleccionando de una lista y validando cantidad
                    if (inventario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay productos en el inventario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                        continue;
                    }
                    Producto[] opcionesProd = inventario.toArray(new Producto[0]);
                    Producto seleccionado = (Producto) JOptionPane.showInputDialog(null,
                            "Seleccione el producto a vender:", "Venta",
                            JOptionPane.QUESTION_MESSAGE, null, opcionesProd, opcionesProd[0]);
                    if (seleccionado == null) {
                        continue;
                    }
                    int cantidad = Entrada.leerEntero("Cantidad a vender (1 a 100):", 1, 100);
                    seleccionado.vender(cantidad);
                    JOptionPane.showMessageDialog(null,
                            "Venta realizada. Nuevo stock de " + seleccionado.getNombre() + ": " + seleccionado.getStock(),
                            "Venta exitosa", JOptionPane.INFORMATION_MESSAGE);

                } else if (opcion == 2) {
                    // PUNTO DE ENTRADA 3: Eliminar producto con confirmacion irreversible (showConfirmDialog)
                    if (inventario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay productos para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                        continue;
                    }
                    Producto[] opcionesProd = inventario.toArray(new Producto[0]);
                    Producto aEliminar = (Producto) JOptionPane.showInputDialog(null,
                            "Seleccione el producto a eliminar:", "Eliminar",
                            JOptionPane.QUESTION_MESSAGE, null, opcionesProd, opcionesProd[0]);
                    if (aEliminar == null) {
                        continue;
                    }
                    int confirmar = JOptionPane.showConfirmDialog(null,
                            "Esta accion no se puede deshacer.\nConfirma eliminar: " + aEliminar.getNombre() + "?",
                            "Confirmar eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    if (confirmar == JOptionPane.YES_OPTION) {
                        inventario.remove(aEliminar);
                        JOptionPane.showMessageDialog(null, "Producto eliminado.", "Listo", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "Eliminacion cancelada.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
                    }

                } else if (opcion == 3) {
                    if (inventario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Inventario vacio.", "Inventario", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        StringBuilder sb = new StringBuilder("<html><b>Productos disponibles:</b><br>");
                        for (Producto p : inventario) {
                            sb.append(p.toString()).append("<br>");
                        }
                        sb.append("</html>");
                        JOptionPane.showMessageDialog(null, sb.toString(), "Inventario", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } catch (IllegalArgumentException | IllegalStateException | StockInsuficienteException e) {                // Atrapamos tanto las cancelaciones como las reglas de negocio lanzadas con throw
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "Operacion no completada", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 4 && opcion != JOptionPane.CLOSED_OPTION);
    }
}