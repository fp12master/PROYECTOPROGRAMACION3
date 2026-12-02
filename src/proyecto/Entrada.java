package proyecto;

import javax.swing.JOptionPane;

public class Entrada {
    public static int validarEntero(String texto, int min, int max) {
        int valor = Integer.parseInt(texto.trim());
        if (valor < min || valor > max) {
            // Uso de throw: indica que el numero esta fuera del rango permitido
            throw new IllegalArgumentException("El valor " + valor + " debe estar entre " + min + " y " + max);
        }
        return valor;
    }

    public static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, mensaje, "Entrada de datos", JOptionPane.QUESTION_MESSAGE);
            if (texto == null) {
                // Uso de throw: comunica que el usuario cancelo el dialogo
                throw new IllegalStateException("Operacion cancelada por el usuario");
            }
            // Bloque try-catch: atrapa errores de formato numerico y de rango sin cerrar el programa
            try {
                return validarEntero(texto, min, max);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Dato imposible: \"" + texto + "\" no es un numero entero.",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null,
                        e.getMessage(),
                        "Fuera de rango", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public static String leerTexto(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, mensaje, "Entrada de datos", JOptionPane.QUESTION_MESSAGE);
            if (texto == null) {
                // Uso de throw: comunica cancelacion
                throw new IllegalStateException("Operacion cancelada por el usuario");
            }
            if (!texto.trim().isEmpty()) {
                return texto.trim();
            }
            JOptionPane.showMessageDialog(null,
                    "El texto no puede quedar en blanco.",
                    "Dato requerido", JOptionPane.WARNING_MESSAGE);
        }
    }
}