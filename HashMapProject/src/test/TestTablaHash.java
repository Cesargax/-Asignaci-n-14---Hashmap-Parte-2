
package test;

import estructuras.TablaHash;

/**
 *
 * @author cesar
 */


public class TestTablaHash {

    public static void main(String[] args) {

        TablaHash<String, Integer> mapa = new TablaHash<>();

        mapa.put("manzana", 5);
        mapa.put("pera", 3);
        mapa.put("manzana", 10);

        System.out.println("manzana = " + mapa.get("manzana"));
        System.out.println("pera = " + mapa.get("pera"));
        System.out.println("size = " + mapa.size());

        System.out.println("elimino pera: " + mapa.remove("pera"));
        System.out.println("size = " + mapa.size());

        for (int i = 0; i < 50; i++) {
            mapa.put("k" + i, i);
        }

        System.out.println("size final = " + mapa.size());
        System.out.println("valor k25 = " + mapa.get("k25"));
    }
}
