import java.io.Serializable;

/**
 * TAD Pila (LIFO). Implementación propia con nodos enlazados.
 * Reutilizada de la actividad de Digiturno.
 */
public class Pila<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private static class Nodo<T> implements Serializable {
        private static final long serialVersionUID = 1L;
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> tope;
    private int tamano;

    public Pila() { tope = null; tamano = 0; }

    public void apilar(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamano++;
    }

    public T desapilar() {
        if (estaVacia()) throw new IllegalStateException("No se puede desapilar: la pila está vacía.");
        T dato = tope.dato;
        tope = tope.siguiente;
        tamano--;
        return dato;
    }

    public T verTope() {
        if (estaVacia()) throw new IllegalStateException("La pila está vacía.");
        return tope.dato;
    }

    public boolean estaVacia() { return tamano == 0; }
    public int tamano() { return tamano; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = tope;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(", ");
            actual = actual.siguiente;
        }
        sb.append("]");
        return sb.toString();
    }
}
