package proyecto;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ServidorTienda {
    private static RepositorioProductos repo = new RepositorioProductos();
    private static AtomicInteger totalPeticiones = new AtomicInteger(0);

    private static void responder(HttpExchange ex, int codigo, String tipo, String cuerpo) throws IOException {
        byte[] datos = cuerpo.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", tipo + "; charset=utf-8");
        ex.sendResponseHeaders(codigo, datos.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(datos);
        }
    }

    private static String error(String mensaje) {
        return "{\"error\": \"" + mensaje + "\"}";
    }

    public static void main(String[] args) throws IOException {
        HttpServer servidor = HttpServer.create(new InetSocketAddress(8080), 0);

        servidor.createContext("/", ex -> {
            totalPeticiones.incrementAndGet();
            responder(ex, 200, "text/html", Files.readString(Path.of("index.html")));
        });

        servidor.createContext("/productos", ex -> {
            totalPeticiones.incrementAndGet();
            responder(ex, 200, "application/json", repo.listarJson());
        });

        servidor.createContext("/producto", ex -> {
            totalPeticiones.incrementAndGet();
            String consulta = ex.getRequestURI().getQuery();
            String id = consulta == null ? "" : consulta.replace("id=", "");
            try {
                responder(ex, 200, "application/json", repo.buscar(id).toJson());
            } catch (ProductoNoEncontradoException e) {
                responder(ex, 404, "application/json", error(e.getMessage()));
            } catch (DatoInvalidoException e) {
                responder(ex, 400, "application/json", error(e.getMessage()));
            }
        });

        servidor.createContext("/estadisticas", ex ->
                responder(ex, 200, "application/json",
                        "{\"peticiones_atendidas\": " + totalPeticiones.get() + "}"));

        servidor.setExecutor(Executors.newFixedThreadPool(4));
        servidor.start();
        System.out.println("Servidor Tienda activo en http://localhost:8080");
    }
}