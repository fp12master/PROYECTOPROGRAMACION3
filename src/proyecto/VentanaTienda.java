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
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaTienda extends JFrame {
    private Producto producto;
    private JLabel lblStock = new JLabel();
    private JTextField txtCantidad = new JTextField();
    private JButton btnVender = new JButton("Registrar Venta");
    private JButton btnReporte = new JButton("Generar Reporte");
    private JProgressBar barraProgreso = new JProgressBar(0, 10);
    private JLabel lblEstado = new JLabel("Listo");

    public VentanaTienda(Producto producto) {
        super("Control de Ventas - " + producto.getNombre());
        this.producto = producto;

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblStock.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblStock.setForeground(new Color(0x1E7A46));
        barraProgreso.setStringPainted(true);
        barraProgreso.setForeground(new Color(0x1E7A46));

        panel.add(new JLabel("Stock disponible:"));
        panel.add(lblStock);
        panel.add(new JLabel("Cantidad a vender:"));
        panel.add(txtCantidad);
        panel.add(new JLabel());
        panel.add(btnVender);
        panel.add(new JLabel("Auditoria:"));
        panel.add(btnReporte);
        panel.add(lblEstado);
        panel.add(barraProgreso);

        add(panel);

        btnVender.addActionListener(e -> procesarVenta());
        btnReporte.addActionListener(e -> generarReporteEnHilo());

        actualizarVista();
        setSize(420, 245);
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
            txtCantidad.setText("");
            txtCantidad.requestFocus();
        }
    }

    private void generarReporteEnHilo() {
        btnReporte.setEnabled(false);
        barraProgreso.setValue(0);
        lblEstado.setText("Procesando...");

        Thread trabajador = new Thread(() -> {
            for (int paso = 1; paso <= 10; paso++) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ex) {
                    return;
                }
                int avance = paso;
                SwingUtilities.invokeLater(() -> barraProgreso.setValue(avance));
            }
            SwingUtilities.invokeLater(() -> {
                lblEstado.setText("Reporte listo");
                btnReporte.setEnabled(true);
            });
        });
        trabajador.start();
    }

    private void actualizarVista() {
        lblStock.setText(producto.getStock() + " unidades ($" + producto.getPrecio() + " c/u)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new VentanaTienda(new Producto(1, "Teclado Mecanico", "Perifericos", 45, 10)).setVisible(true));
    }
}