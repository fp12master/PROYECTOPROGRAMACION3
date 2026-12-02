package proyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaTienda extends JFrame {
    private Producto producto;
    private JLabel lblStock = new JLabel();
    private JTextField txtCantidad = new JTextField();
    private JButton btnVender = new JButton("Registrar Venta");

    public VentanaTienda(Producto producto) {
        super("Control de Ventas - " + producto.getNombre());
        this.producto = producto;

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblStock.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblStock.setForeground(new Color(0x1E7A46));

        panel.add(new JLabel("Stock disponible:"));
        panel.add(lblStock);
        panel.add(new JLabel("Cantidad a vender:"));
        panel.add(txtCantidad);
        panel.add(new JLabel());
        panel.add(btnVender);

        add(panel);

        btnVender.addActionListener(e -> procesarVenta());

        actualizarVista();
        setSize(380, 175);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void procesarVenta() {
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            producto.vender(cantidad);
            actualizarVista();
            JOptionPane.showMessageDialog(this,
                    "Venta registrada correctamente.",
                    "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Escriba un numero entero valido.",
                    "Dato invalido", JOptionPane.ERROR_MESSAGE);
        } catch (StockInsuficienteException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage() + " (Faltan " + ex.getFaltante() + " unidades)",
                    "Sin existencias", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Cantidad invalida", JOptionPane.WARNING_MESSAGE);
        } finally {
            // Bloque finally: limpia el campo siempre, haya o no excepcion
            txtCantidad.setText("");
            txtCantidad.requestFocus();
        }
    }

    private void actualizarVista() {
        lblStock.setText(producto.getStock() + " unidades ($" + producto.getPrecio() + " c/u)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new VentanaTienda(new Producto(1, "Teclado Mecanico", "Perifericos", 45, 10)).setVisible(true));
    }
}