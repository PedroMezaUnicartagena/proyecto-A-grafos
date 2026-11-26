/**
 * Contenedor simple de los datos ya leídos desde el archivo JSON del mapa.
 * Lo produce {@link LectorMapaJSON#leer(String)} y lo consume
 * {@code Grafo.cargarDesdeJSON(DatosMapa)}.
 *
 * Se entrega completa: es solo una estructura de transporte de datos
 * (no contiene lógica de TAD).
 */
public class DatosMapa {
    public Vertice[] vertices;
    public String[] aristaOrigen;
    public String[] aristaDestino;
    public double[] aristaDistancia;
}
