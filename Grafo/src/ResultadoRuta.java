import java.io.Serializable;

/**
 * Contenedor del resultado producido por {@code Grafo.dijkstra(...)}:
 * la secuencia de nombres de vértices que conforman la ruta más corta
 * y la distancia total acumulada.
 *
 * Se entrega completa: el estudiante solo debe construir un objeto de
 * este tipo y llenarlo dentro del método TODO {@code dijkstra}.
 */
public class ResultadoRuta implements Serializable {
    private static final long serialVersionUID = 1L;

    private Lista<String> ruta;
    private double distanciaTotal;
    private boolean existeRuta;

    public ResultadoRuta(Lista<String> ruta, double distanciaTotal, boolean existeRuta) {
        this.ruta = ruta;
        this.distanciaTotal = distanciaTotal;
        this.existeRuta = existeRuta;
    }

    public Lista<String> getRuta() { return ruta; }
    public double getDistanciaTotal() { return distanciaTotal; }
    public boolean isExisteRuta() { return existeRuta; }

    @Override
    public String toString() {
        if (!existeRuta || ruta == null || ruta.estaVacia()) {
            return "No existe una ruta entre los puntos indicados.";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String nombre : ruta) {
            sb.append(nombre);
            if (i < ruta.tamano() - 1) sb.append(" -> ");
            i++;
        }
        sb.append("  (distancia total: ").append(distanciaTotal).append(" km)");
        return sb.toString();
    }
}
