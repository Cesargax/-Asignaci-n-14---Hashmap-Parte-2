
package estructuras;

import java.util.LinkedList;
import java.util.Iterator;

/**
 * Implementación de una Tabla Hash utilizando Encadenamiento Separado
 * (Separate Chaining) para el manejo de colisiones.
 *
 * El factor de carga máximo permitido es 0.75. Cuando se supera, la
 * tabla se redimensiona automáticamente duplicando su capacidad.
 *
 * @param <K> Tipo de las claves
 * @param <V> Tipo de los valores
 * @author cesar
 * @version 1.0
 */
public class TablaHash<K, V> implements Diccionario<K, V> {

    /**
     * Nodo interno que representa un par clave-valor dentro de un bucket.
     */
    private class Nodo {
        K key;
        V value;

        /**
         * Constructor del nodo.
         *
         * @param key Clave única del elemento
         * @param value Valor asociado
         */
        Nodo(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Nodo>[] tabla;
    private int size;
    private int capacidad;
    private static final double FACTOR_CARGA_MAX = 0.75;

    /**
     * Constructor por defecto.
     * Inicializa la tabla con capacidad 11 (número primo).
     */
    @SuppressWarnings("unchecked")
    public TablaHash() {
        this.capacidad = 11;
        this.tabla = (LinkedList<Nodo>[]) new LinkedList[capacidad];
        this.size = 0;

        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }
    }

    /**
     * Calcula el índice hash de una clave,
     * asegurando que el resultado sea positivo.
     *
     * @param key Clave a procesar
     * @return Índice válido en el rango [0, capacidad-1]
     */
    private int hash(K key) {
        return (key.hashCode() & 0x7fffffff) % capacidad;
    }

    /**
     * Inserta un par clave-valor en la tabla hash.
     * Si la clave ya existe, actualiza su valor.
     * Si el factor de carga excede 0.75, se llama automáticamente a resize().
     *
     * Complejidad promedio: O(1)
     * Complejidad peor caso: O(n)
     *
     * @param key Clave del elemento (no puede ser null)
     * @param value Valor asociado a la clave
     * @throws NullPointerException si key es null
     */
    @Override
    public void put(K key, V value) {
        if (key == null) throw new NullPointerException("La clave no puede ser null");

        int indice = hash(key);
        LinkedList<Nodo> bucket = tabla[indice];

        for (Nodo nodo : bucket) {
            if (nodo.key.equals(key)) {
                nodo.value = value;
                return;
            }
        }

        bucket.add(new Nodo(key, value));
        size++;

        if ((double) size / capacidad >= FACTOR_CARGA_MAX) {
            resize();
        }
    }

    /**
     * Recupera el valor asociado a una clave.
     *
     * Complejidad promedio: O(1)
     *
     * @param key Clave a buscar
     * @return Valor asociado, o null si no existe
     */
    @Override
    public V get(K key) {
        int indice = hash(key);
        LinkedList<Nodo> bucket = tabla[indice];

        for (Nodo nodo : bucket) {
            if (nodo.key.equals(key)) {
                return nodo.value;
            }
        }
        return null;
    }

    /**
     * Elimina un elemento de la tabla.
     *
     * Complejidad promedio: O(1)
     *
     * @param key Clave del elemento a eliminar
     * @return Valor eliminado, o null si no existe
     */
    @Override
    public V remove(K key) {
        int indice = hash(key);
        LinkedList<Nodo> bucket = tabla[indice];

        Iterator<Nodo> it = bucket.iterator();
        while (it.hasNext()) {
            Nodo nodo = it.next();
            if (nodo.key.equals(key)) {
                V valor = nodo.value;
                it.remove();
                size--;
                return valor;
            }
        }

        return null;
    }

    /**
     * Verifica si una clave existe en la tabla.
     *
     * @param key Clave a buscar
     * @return true si existe, false en caso contrario
     */
    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * Retorna la cantidad de elementos almacenados.
     *
     * @return Número de elementos
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Redimensiona la tabla cuando el factor de carga es mayor o igual a 0.75.
     * Duplica la capacidad y reinserta todos los elementos en sus nuevas posiciones.
     *
     * Complejidad: O(n)
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Nodo>[] tablaVieja = tabla;

        capacidad = capacidad * 2;
        tabla = (LinkedList<Nodo>[]) new LinkedList[capacidad];

        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }

        int oldSize = size;
        size = 0;

        for (LinkedList<Nodo> bucket : tablaVieja) {
            for (Nodo nodo : bucket) {
                put(nodo.key, nodo.value);
            }
        }

        size = oldSize;
    }
    public int getCapacidad() {
    return this.capacidad;
}

public java.util.List<K> keys() {
    java.util.List<K> resultado = new java.util.ArrayList<>();
    for (LinkedList<Nodo> bucket : tabla) {
        for (Nodo n : bucket) {
            resultado.add(n.key);
        }
    }
    return resultado;
}

}
