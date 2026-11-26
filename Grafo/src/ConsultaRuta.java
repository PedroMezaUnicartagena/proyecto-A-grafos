import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Registro histórico de una consulta de ruta realizada por el usuario.
 * Se guarda en el archivo binario de historial.
 *
 * Se entrega completa.
 */
public class ConsultaRuta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String origen;
    private String destino;
    private String rutaEncontrada;
    private double distanciaTotal;
    private String fechaHora;

    public ConsultaRuta(String origen, String destino, String rutaEncontrada, double distanciaTotal) {
        this.origen = origen;
        this.destino = destino;
        this.rutaEncontrada = rutaEncontrada;
        this.distanciaTotal = distanciaTotal;
        this.fechaHora = LocalDateTime.now().toString();
    }

    @Override
    public String toString() {
        return fechaHora + " | " + origen + " -> " + destino
                + " | Ruta: " + rutaEncontrada
                + " | Distancia: " + distanciaTotal + " km";
    }
}
