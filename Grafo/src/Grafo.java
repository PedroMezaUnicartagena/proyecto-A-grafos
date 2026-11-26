import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/****************************************************************************
 * Palabra de honor:
 * - No he discutido ni mostrado el código de mi programa con alguien que no sea mi
 *   compañero de CIPA, Profesor o con el monitor asignado a este curso.
 * - No he utilizado código obtenido de otro u otros estudiantes,
 *   o cualquier otra fuente no autorizada, ya sea modificado o sin modificar.
 * - Si llego a hacer uso de código de IA Generativa, debo indicar con exactitud
 *   qué análisis del código realicé.
 * - Si cualquier código o documentación utilizada en mi programa no es de mi autoría,
 *   debo señalarlo claramente con una cita apropiada en los comentarios de mi programa.
 * - No copio y pego código de IA generativa sin analizarlo.
 *
 * <Pedro Alfonso Meza Gonzalez – 7502420034> (integrante 1)
 * <Ivan Dario Puerta Alvarez – 7502420022> (integrante 2)
 * <Steven David Mestra Mendoza - 7502623003> (integrante 3)
 * <Maria Camila Lopez Villa - > (integrante 4)
 *
 ****************************************************************************/

/**
 * TAD Grafo ponderado no dirigido para el Sistema de Rutas de Entrega
 * Urbana.
 *
 * CÓDIGO BASE — Proyecto de Fin de Curso (Opción A: Grafos y Dijkstra).
 *
 * Debes completar los métodos marcados con // TODO. No modifiques las
 * firmas de los métodos, los atributos, ni los métodos ya resueltos.
 *
 * Representación interna: matriz de adyacencia propia (double[][]),
 * sin usar ninguna colección de java.util (no ArrayList, no
 * LinkedList, no HashMap, no Queue, no Stack). Los vértices se
 * almacenan en la clase Lista<T> ya construida en la actividad de
 * Digiturno; los recorridos usan las clases Cola<T> y Pila<T> también
 * reutilizadas de esa actividad.
 *
 * Convención de la matriz: distancias[i][j] contiene la distancia de
 * la calle entre el vértice de índice i y el de índice j, o el valor
 * SIN_CONEXION (-1.0) si no existe una calle directa entre ellos. Por
 * ser un grafo NO dirigido, cada arista debe reflejarse en ambas
 * posiciones simétricas: distancias[i][j] y distancias[j][i].
 *
 * Para verificar tu trabajo sin abrir la interfaz gráfica, ejecuta la
 * clase Pruebas (Pruebas.java), que contiene una serie de casos con
 * su resultado esperado. Para probarlo con la interfaz gráfica
 * completa, ejecuta la clase VentanaPrincipal (Main).
 */
public class Grafo {

    /** Valor centinela: indica que no existe conexión directa entre dos vértices. */
    public static final double SIN_CONEXION = -1.0;

    private Lista<Vertice> vertices;
    private double[][] distancias;
    private int capacidad;
    private Lista<ConsultaRuta> historialConsultas;

    public Grafo() {
        vertices = new Lista<>();
        capacidad = 10;
        distancias = new double[capacidad][capacidad];
        inicializarMatriz(distancias, capacidad);
        historialConsultas = new Lista<>();
    }

    // ----------------------------------------------------------------
    // Métodos de apoyo YA RESUELTOS (no son TODO, no los modifiques).
    // ----------------------------------------------------------------

    private void inicializarMatriz(double[][] m, int tamano) {
        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                m[i][j] = SIN_CONEXION;
            }
        }
    }

    /**
     * Duplica la capacidad de la matriz de adyacencia cuando se llena,
     * conservando los datos existentes. Llámalo desde tu propio
     * método agregarVertice() antes de registrar un vértice nuevo,
     * si vertices.tamano() ya alcanzó la capacidad actual.
     */
    private void asegurarCapacidad() {
        if (vertices.tamano() < capacidad) return;
        int nuevaCapacidad = capacidad * 2;
        double[][] nuevaMatriz = new double[nuevaCapacidad][nuevaCapacidad];
        inicializarMatriz(nuevaMatriz, nuevaCapacidad);
        for (int i = 0; i < capacidad; i++) {
            for (int j = 0; j < capacidad; j++) {
                nuevaMatriz[i][j] = distancias[i][j];
            }
        }
        distancias = nuevaMatriz;
        capacidad = nuevaCapacidad;
    }

    /**
     * Busca la posición (índice) de un vértice por su nombre.
     * @return el índice en la Lista de vértices, o -1 si no existe.
     */
    private int indiceDe(String nombre) {
        for (int i = 0; i < vertices.tamano(); i++) {
            if (vertices.obtener(i).getNombre().equals(nombre)) return i;
        }
        return -1;
    }

    /** Cantidad de vértices actualmente en el grafo. */
    public int cantidadVertices() { return vertices.tamano(); }

    /** Vértice almacenado en la posición indicada. */
    public Vertice obtenerVertice(int indice) { return vertices.obtener(indice); }

    /** Valor crudo de la matriz de adyacencia entre las posiciones i y j (uso del PanelMapa). */
    public double obtenerPeso(int i, int j) { return distancias[i][j]; }

    /** Agrega una consulta de ruta ya calculada al historial en memoria. */
    public void agregarConsultaAlHistorial(ConsultaRuta c) { historialConsultas.agregar(c); }

    public Lista<ConsultaRuta> getHistorialConsultas() { return historialConsultas; }

    // ----------------------------------------------------------------
    // TODO 1: agregarVertice
    // ----------------------------------------------------------------
    /*
     * TODO 1 - Agregar un nuevo punto (vértice) al grafo.
     *
     * Debes:
     *  1) Verificar que no exista ya un vértice con ese nombre (usa
     *     indiceDe(nombre) == -1); si ya existe, retorna false.
     *  2) Llamar a asegurarCapacidad() para garantizar espacio en la
     *     matriz antes de agregar el nuevo vértice.
     *  3) Agregar el nuevo Vertice(nombre, x, y) a la Lista "vertices"
     *     usando el método agregar(...).
     *  4) Retornar true.
     *
     * No necesitas tocar la matriz de distancias aquí: al crearse ya
     * quedó inicializada con SIN_CONEXION en todas las posiciones, y
     * asegurarCapacidad() ya se encarga de preservar ese valor si la
     * matriz crece.
     *
     * @return true si se agregó correctamente, false si ya existía un vértice con ese nombre.
     */
    /**
     * este metodo agrega un vertice a la lista de vertices del grafo
     * verificando primero el tamaño y que no haya un vertice con el mismo nombre
     *
     *
     * @param nombre nombre del vertice
     * @param x coordenada x del vertice para ser dibujado
     * @param y cordenada y del vertice para ser dibujado
     * @return retorna true si el vertice es creado correctamente y false si no
     *
     */
    public boolean agregarVertice(String nombre, int x, int y) {
        if (indiceDe(nombre) != -1){
            return false;
        }
        asegurarCapacidad();
        vertices.agregar(new Vertice(nombre, x, y));
        return true;
    }

    // ----------------------------------------------------------------
    // TODO 2: eliminarVertice
    // ----------------------------------------------------------------
    /*
     * TODO 2 - Eliminar un punto (vértice) del grafo, junto con todas
     * las calles que llegaban o salían de él.
     *
     * Debes:
     *  1) Buscar el índice del vértice con indiceDe(nombre); si no
     *     existe (-1), retorna false.
     *  2) Construir una nueva Lista<Vertice> que contenga todos los
     *     vértices actuales EXCEPTO el que se va a eliminar.
     *  3) Construir una nueva matriz double[capacidad][capacidad],
     *     inicializada con SIN_CONEXION (usa inicializarMatriz), y
     *     copiar allí los valores de la matriz actual, saltando la
     *     fila y la columna que corresponden al vértice eliminado
     *     (esto "cierra el hueco" dejado por el vértice eliminado).
     *  4) Reemplazar el campo "vertices" por la nueva lista y
     *     "distancias" por la nueva matriz.
     *  5) Retornar true.
     *
     * Pista: necesitas dos contadores independientes (uno para las
     * filas y otro para las columnas de la nueva matriz) que solo
     * avancen cuando NO estés en la fila/columna del vértice eliminado.
     *
     * @return true si se eliminó correctamente, false si el vértice no existía.
     */

    /**
     * metod para eliminar un vertice
     *
     * @param nombre el nombre del vertice a eliminar
     * @return true si es satisfactorio false si no
     */
    public boolean eliminarVertice(String nombre) {
        int indice = indiceDe(nombre);
        if (indice==-1){
            return false;
        }

        Lista<Vertice> nuevosVertices = new Lista<Vertice>();
        for(int i=0;i<cantidadVertices();i++){
            if(i==indice){
                continue;
            }
            nuevosVertices.agregar(vertices.obtener(i));
        }
        double[][] matriz = new double[capacidad][capacidad];
        inicializarMatriz(matriz, capacidad);

        for (int i=0;i<capacidad;i++){
            for (int j=0;j<capacidad;j++){
                if (i == indice || j == indice){
                    continue;
                }
                matriz[i][j] = distancias[i][j];
            }
        }
        vertices = nuevosVertices;
        return true;

    }

    // ----------------------------------------------------------------
    // TODO 3: agregarArista
    // ----------------------------------------------------------------
    /*
     * TODO 3 - Registrar una calle (arista) entre dos puntos existentes.
     *
     * Debes:
     *  1) Obtener los índices de v1 y v2 con indiceDe(...); si alguno
     *     no existe (-1), retorna false.
     *  2) Registrar la distancia en AMBAS direcciones de la matriz
     *     (distancias[i][j] y distancias[j][i]), ya que el grafo es
     *     no dirigido.
     *  3) Retornar true.
     *
     * @return true si se agregó correctamente, false si algún vértice no existe.
     */

    /**
     * Metodo que agrega una arista al grafo le da una distancia a v1 y v2
     * @param v1 vertice 1
     * @param v2 vertice 2
     * @param distancia distancia entre vertices
     * @return true si es satisfactorio false si no
     */
    public boolean agregarArista(String v1, String v2, double distancia) {
        int indexv1 = indiceDe(v1);
        int indexv2 = indiceDe(v2);

        if (indexv1 ==-1 || indexv2==-1){
            return false;
        }

        distancias[indexv1][indexv2] = distancia;
        distancias[indexv2][indexv1] = distancia;

        return true;
    }

    // ----------------------------------------------------------------
    // TODO 4: eliminarArista
    // ----------------------------------------------------------------
    /**
     * TODO 4 - Eliminar la calle (arista) entre dos puntos.
     *
     * Debes:
     *  1) Obtener los índices de v1 y v2; si alguno no existe, retorna false.
     *  2) Asignar SIN_CONEXION en ambas direcciones de la matriz.
     *  3) Retornar true.
     *
     * @return true si se eliminó correctamente, false si algún vértice no existe.
     */
    public boolean eliminarArista(String v1, String v2) {
        int indexv1 = indiceDe(v1);
        int indexv2 = indiceDe(v2);
        if(indexv1 == -1 || indexv2 == -1){
            return false;
        }
        distancias[indexv1][indexv2] = SIN_CONEXION;
        distancias[indexv2][indexv1] = SIN_CONEXION;
        return true;
    }

    // ----------------------------------------------------------------
    // TODO 5: sonAdyacentes
    // ----------------------------------------------------------------
    /*
     * TODO 5 - Consultar si existe una calle directa entre dos puntos.
     *
     * Debes:
     *  1) Obtener los índices de v1 y v2; si alguno no existe, retorna false.
     *  2) Retornar true si distancias[i][j] es distinto de SIN_CONEXION.
     */

    /**
     * Metodo qu devuelve si un vertice es adjacente con otro
     *
     * @param v1 vertice 1
     * @param v2 vertice 2
     * @return retorna true si hay una conexion directa entre v1 y v2
     */
    public boolean sonAdyacentes(String v1, String v2) {
        int indexv1 = indiceDe(v1);
        int indexv2 = indiceDe(v2);
        if(indexv1 == -1 || indexv2 == -1){
            return false;
        }
        if (distancias[indexv1][indexv2] != SIN_CONEXION){
            return true;
        }
        return false;
    }

    // ----------------------------------------------------------------
    // TODO 6: grado
    // ----------------------------------------------------------------
    /*
     * TODO 6 - Calcular el grado de un vértice: cuántas calles lo conectan.
     *
     * Debes:
     *  1) Obtener el índice de v; si no existe, retorna -1.
     *  2) Recorrer la fila correspondiente de la matriz, contando
     *     cuántas posiciones (distintas de la propia diagonal) tienen
     *     un valor distinto de SIN_CONEXION.
     *  3) Retornar ese conteo.
     */

    /**
     * retorna el grado de un vertice (con cuantos vertices tiene conexion)
     * @param v vertice
     * @return numero de vertices con los que tiene conexion o tambien llamado grado
     */
    public int grado(String v) {
        int index = indiceDe(v);
        if(index == -1){
            return -1;
        }
        int contador =0;
        for(int i=0;i<vertices.tamano();i++){
            if (i == index){
                continue;
            }
            if(distancias[index][i]!=SIN_CONEXION){
                contador++;
            }
        }
        return contador;
    }

    // ----------------------------------------------------------------
    // TODO 7: recorridoBFS
    // ----------------------------------------------------------------
    /*
     * TODO 7 - Recorrido en anchura (BFS) a partir de un punto de partida.
     *
     * Debes implementar el algoritmo tal como se describe a
     * continuación (mismo algoritmo del problemario de referencia):
     *  1. Marcar el vértice de partida.
     *  2. Meter el vértice de partida en una Cola<Integer> (encolar el
     *     ÍNDICE del vértice, no su nombre).
     *  3. Repetir mientras la cola no esté vacía:
     *     a. Desencolar un índice w; agregar su nombre al resultado.
     *     b. Recorrer todos los vértices j adyacentes a w (usa la
     *        matriz: distancias[w][j] != SIN_CONEXION) que NO estén
     *        marcados; márcalos y enconlarlos.
     *  4. Retornar el resultado.
     *
     * Usa un arreglo boolean[] del tamaño de cantidadVertices() para
     * llevar el control de qué vértices ya están marcados.
     *
     * @param origen nombre del vértice de partida.
     * @return una Lista con los nombres de los vértices en el orden en que fueron visitados.
     */

    /**
     * recorrido en anchura desde el origen utiliza una cola
     *
     * @param origen origen del recorrido
     * @return retorna una lista con el resultado del recorrido
     */
    public Lista<String> recorridoBFS(String origen) {
        if (indiceDe(origen) == -1) {
            return new Lista<String>();
        }
        Lista<String> resultado = new Lista<String>();
        boolean[] marcados = new boolean[vertices.tamano()];
        Cola<Integer> miCola = new Cola<Integer>();
        marcados[indiceDe(origen)] = true;
        miCola.encolar(indiceDe(origen));


        while (!miCola.estaVacia()){
            int index = miCola.desencolar();
            resultado.agregar(vertices.obtener(index).getNombre());
            for(int i =0;i<vertices.tamano();i++){
                if(distancias[index][i] != SIN_CONEXION && marcados[i] == false){
                    marcados[i]=true;
                    miCola.encolar(i);
                }
            }
        }
        return resultado;
    }

    // ----------------------------------------------------------------
    // TODO 8: recorridoDFS
    // ----------------------------------------------------------------
    /*
     * TODO 8 - Recorrido en profundidad (DFS) a partir de un punto de partida.
     *
     * Es EXACTAMENTE el mismo algoritmo del TODO 7 (recorridoBFS), con
     * una única diferencia: en vez de una Cola<Integer> debes usar una
     * Pila<Integer>. Ese cambio de estructura (FIFO vs. LIFO) es lo
     * que convierte el recorrido por anchura en un recorrido en
     * profundidad.
     *
     * @param origen nombre del vértice de partida.
     * @return una Lista con los nombres de los vértices en el orden en que fueron visitados.
     */

    /**
     * REcorrido en profundidad utiliza una pila
     * @param origen origen del recorrido
     * @return retorna una loista con el resultado del recorrido (al usar una estructura de datos diferente cambia el recorrido)
     */
    public Lista<String> recorridoDFS(String origen) {
        if (indiceDe(origen) == -1) {
            return new Lista<String>();
        }
        Lista<String> resultado = new Lista<String>();
        boolean[] marcados = new boolean[vertices.tamano()];
        Pila<Integer> miPila = new Pila<Integer>();
        marcados[indiceDe(origen)] = true;
        miPila.apilar(indiceDe(origen));


        while (!miPila.estaVacia()){
            int index = miPila.desapilar();
            resultado.agregar(vertices.obtener(index).getNombre());
            for(int i =0;i<vertices.tamano();i++){
                if(distancias[index][i] != SIN_CONEXION && marcados[i] == false){
                    marcados[i]=true;
                    miPila.apilar(i);
                }
            }
        }
        return resultado;
    }

    // ----------------------------------------------------------------
    // TODO 9: dijkstra
    // ----------------------------------------------------------------
    /*
     * TODO 9 - Calcular la ruta de menor distancia total entre dos
     * puntos, usando el algoritmo de Dijkstra.
     *
     * Debes:
     *  1) Sea n = cantidadVertices(). Crear tres arreglos de tamaño n:
     *     - double[] dist: distancia mínima conocida desde el origen
     *       a cada vértice. Inicializa todo en Double.POSITIVE_INFINITY,
     *       excepto dist[origen] = 0.
     *     - boolean[] visitado: inicialmente todo en false.
     *     - int[] predecesor: el vértice anterior en el mejor camino
     *       encontrado hasta ahora hacia cada vértice. Inicializa en -1.
     *  2) Repetir n veces:
     *     a. Buscar el vértice NO visitado con menor dist[] (si no hay
     *        ninguno alcanzable, termina el ciclo).
     *     b. Marcarlo como visitado.
     *     c. Para cada vecino j de ese vértice (según la matriz) que
     *        no esté visitado: si "dist[actual] + distancias[actual][j]"
     *        es menor que dist[j], actualiza dist[j] y predecesor[j].
     *  3) Si dist[destino] sigue siendo infinito, no existe ruta:
     *     retorna new ResultadoRuta(new Lista<>(), 0, false).
     *  4) Si existe ruta, reconstruye la secuencia de nombres desde el
     *     destino hacia el origen usando el arreglo predecesor (una
     *     Pila<String> es muy útil aquí para invertir el orden), y
     *     retorna new ResultadoRuta(rutaEnOrden, dist[destino], true).
     *
     * @param origen nombre del vértice de partida.
     * @param destino nombre del vértice de llegada.
     * @return un ResultadoRuta con la secuencia de nombres y la distancia total, o sin ruta si no es alcanzable.
     */

    /**
     *  Implementacion del algoritmo dijkstra busca la ruta mas corta entre un origen y un destino
     *  se usa una pila para almacenar el resultado del recorrido desde el fin al inicio
     *  se desapila en una cola para tener el recorrido de inicio a fin
     * @param origen origen del recorrido
     * @param destino destino del recorrido
     * @return retorna el ResultadoRuta que continen la ruta, la distancia total y si hay o no ruta posible
     */
    public ResultadoRuta dijkstra(String origen, String destino) {
        int n = vertices.tamano();
        int inicio=indiceDe(origen);
        int fin=indiceDe(destino);

        if(inicio==-1 || fin==-1){
            return new ResultadoRuta(new Lista<>(), 0, false);
        }

        double[] dist = new double[n];
        boolean[] visitado = new boolean[n];
        Integer[] predecesor = new Integer[n];

        for(int i =0;i<n;i++){
            dist[i]= Double.POSITIVE_INFINITY;
            visitado[i]=false;
            predecesor[i]=-1;
        }
        dist[inicio]=0;

        for (int j=0; j<n; j++) {
            int actual = -1;
            double menorDist = Double.POSITIVE_INFINITY;
            for (int i=0; i<n; i++) {
                if (!visitado[i] && dist[i] < menorDist) {
                    menorDist = dist[i];
                    actual = i;
                }
            }

            if (actual==-1) {
                break;
            }

            visitado[actual] = true;

            for (int k=0; k<n; k++) {
                if (!visitado[k] && distancias[actual][k] != SIN_CONEXION) {
                    double nuevaDist = dist[actual] + distancias[actual][k];
                    if (nuevaDist < dist[k]) {
                        dist[k] = nuevaDist;
                        predecesor[k] = actual;
                    }
                }
            }
        }

        if (dist[fin] == Double.POSITIVE_INFINITY) {
            return new ResultadoRuta(new Lista<>(), 0, false);
        }

        Pila<String> pilaRuta = new Pila<>();
        int actual = fin;
        while (actual != -1) {
            pilaRuta.apilar(vertices.obtener(actual).getNombre());
            actual = predecesor[actual];
        }

        Lista<String> ruta = new Lista<>();
        while (!pilaRuta.estaVacia()) {
            ruta.agregar(pilaRuta.desapilar());
        }

        return new ResultadoRuta(ruta, dist[fin], true);
    }

    // ----------------------------------------------------------------
    // TODO 10: cargarDesdeJSON
    // ----------------------------------------------------------------
    /*
     * TODO 10 - Poblar el grafo a partir de los datos ya leídos del
     * archivo JSON (ver LectorMapaJSON, clase ya resuelta).
     *
     * Debes:
     *  1) Recorrer datos.vertices y llamar a agregarVertice(...) por
     *     cada uno (usa v.getNombre(), v.getX(), v.getY()).
     *  2) Recorrer los arreglos paralelos datos.aristaOrigen,
     *     datos.aristaDestino y datos.aristaDistancia (todos con el
     *     mismo tamaño, en el mismo orden) y llamar a
     *     agregarArista(...) por cada posición.
     */

    /**
     *  metodo que agrega la informacion del json al sistema agregando cada uno de los vertices y aristas
     * @param datos datos obtenidos del json
     */
    public void cargarDesdeJSON(DatosMapa datos) {
        for (Vertice vertice: datos.vertices){
            agregarVertice(vertice.getNombre(),vertice.getX(),vertice.getY());
        }

        for (int i=0; i<datos.aristaOrigen.length; i++) {
            agregarArista(datos.aristaOrigen[i],datos.aristaDestino[i],datos.aristaDistancia[i]);
        }
    }

    // ----------------------------------------------------------------
    // TODO 11: guardarHistorialBinario
    // ----------------------------------------------------------------
    /*
     * TODO 11 - Persistencia (escritura binaria) del historial de
     * consultas de ruta.
     *
     * Debes:
     *  1) Verificar que exista la carpeta "datos"; si no, crearla
     *     (usa java.io.File y el método mkdirs()).
     *  2) Abrir un ObjectOutputStream sobre un FileOutputStream que
     *     apunte a "datos/historial_rutas.dat" (usa try-with-resources).
     *  3) Escribir el objeto historialConsultas completo con
     *     oos.writeObject(historialConsultas).
     *  4) Imprimir un mensaje confirmando cuántos registros se
     *     guardaron (historialConsultas.tamano()).
     *  5) Capturar IOException e imprimir un mensaje de error si algo falla.
     */

    /**
     * Metodo que guarda el historico en un archivo binario
     */
    public void guardarHistorialBinario() {
        try {
            File miCarpeta = new File("datos");
            if (!miCarpeta.exists()) {
                miCarpeta.mkdirs();
            }
            try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream("datos/historial_rutas.dat"))) {
                stream.writeObject(historialConsultas);
            }
            System.out.println("se guardaron satisfactoriamente " + historialConsultas.tamano() + " registros") ;
        } catch (IOException e) {
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
