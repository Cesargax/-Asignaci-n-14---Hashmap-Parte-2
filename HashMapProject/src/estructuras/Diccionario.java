
package estructuras;

/**
 *
 * @author cesar
 */

/**
 * Interfaz Diccionario que define las operaciones básicas
 * de una estructura de datos tipo mapa (Map).
 *
 * @param <K> Tipo de las claves
 * @param <V> Tipo de los valores
 */
public interface Diccionario<K, V> {

    /**
     * Inserta un par clave-valor en la estructura.
     * Si la clave ya existe, su valor se actualiza.
     *
     * @param key La clave del elemento (no puede ser null)
     * @param value El valor asociado
     */
    void put(K key, V value);

    /**
     * Obtiene el valor asociado a una clave.
     *
     * @param key La clave a buscar
     * @return El valor asociado, o null si no existe
     */
    V get(K key);

    /**
     * Elimina un elemento dado su clave.
     *
     * @param key La clave del elemento a eliminar
     * @return El valor eliminado, o null si la clave no existe
     */
    V remove(K key);

    /**
     * Verifica si una clave existe en la estructura.
     *
     * @param key Clave a verificar
     * @return true si existe, false si no
     */
    boolean containsKey(K key);

    /**
     * Retorna cuántos elementos hay almacenados.
     *
     * @return tamaño actual
     */
    int size();
}

