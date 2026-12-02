package semana16.excepciones;

public class SinCatchPropia {
    public static void main(String[] args) throws SaldoInsuficienteException {
        Cuenta c = new Cuenta("Luis", 50);
        c.retirar(80);
    }
}