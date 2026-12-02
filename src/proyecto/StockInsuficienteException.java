package proyecto;

// Decision de diseno: Se elige una excepcion CHECKED (hereda de Exception)
// porque quedarse sin existencias es una situacion esperable del negocio
// que la interfaz grafica debe atrapar y comunicar obligatoriamente al usuario.
public class StockInsuficienteException extends Exception {
    private int faltante;

    public StockInsuficienteException(String mensaje, int faltante) {
        super(mensaje);
        this.faltante = faltante;
    }

    public int getFaltante() {
        return faltante;
    }
}