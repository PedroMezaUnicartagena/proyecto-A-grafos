import java.io.Serializable;

/**
 * Representa un punto (vértice) del mapa urbano: un cruce, una bodega o
 * una zona de entrega. Guarda el nombre del punto y las coordenadas
 * (x, y) usadas únicamente para dibujarlo en el panel gráfico.
 *
 * Esta clase se entrega completa.
 */
public class Vertice implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int x;
    private int y;

    public Vertice(String nombre, int x, int y) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
    }

    public String getNombre() { return nombre; }
    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() { return nombre; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vertice)) return false;
        return nombre.equals(((Vertice) obj).nombre);
    }

    @Override
    public int hashCode() { return nombre.hashCode(); }
}
