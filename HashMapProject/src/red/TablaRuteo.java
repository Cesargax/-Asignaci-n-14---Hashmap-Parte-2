package red;

import estructuras.TablaHash;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Tabla de ruteo implementada con TablaHash personalizada.
 */
public class TablaRuteo {
    private TablaHash<String, Ruta> tabla;
    private int consultasExitosas;
    private int consultasFallidas;

    public TablaRuteo() {
        this.tabla = new TablaHash<>();
        this.consultasExitosas = 0;
        this.consultasFallidas = 0;
    }

    public void agregarRuta(Ruta ruta) {
        String clave = ruta.getRedDestino();
        if (tabla.containsKey(clave)) {
            Ruta rutaExistente = tabla.get(clave);
            if (ruta.getMetrica() < rutaExistente.getMetrica()) {
                tabla.put(clave, ruta);
                System.out.println("[UPDATE] Ruta mejorada: " + clave);
            }
        } else {
            tabla.put(clave, ruta);
            System.out.println("[ADD] Nueva ruta: " + clave);
        }
    }

    public Ruta buscarRuta(String ipDestino) {
        for (String red : obtenerRedesOrdenadas()) {
            if (ipPerteneceARedSimplificado(ipDestino, red)) {
                consultasExitosas++;
                return tabla.get(red);
            }
        }

        if (tabla.containsKey("0.0.0.0/0")) {
            consultasExitosas++;
            return tabla.get("0.0.0.0/0");
        }

        consultasFallidas++;
        return null;
    }

    public boolean eliminarRuta(String redDestino) {
        if (tabla.containsKey(redDestino)) {
            tabla.remove(redDestino);
            System.out.println("[DELETE] Ruta eliminada: " + redDestino);
            return true;
        }
        return false;
    }

    private List<String> obtenerRedesOrdenadas() {
        List<String> redes = new ArrayList<>();

        try {
            redes.addAll(tabla.keys());
        } catch (Throwable t) {}

        Collections.sort(redes, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return Integer.compare(extraerPrefijo(b), extraerPrefijo(a));
            }
        });
        return redes;
    }

    private int extraerPrefijo(String red) {
        if (red == null) return 0;
        int idx = red.indexOf('/');
        if (idx == -1) return 0;
        try {
            return Integer.parseInt(red.substring(idx + 1));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private boolean ipPerteneceARedSimplificado(String ipDestino, String red) {
        int slash = red.indexOf('/');
        String base = red.substring(0, slash);
        int pref = extraerPrefijo(red);
        if (pref == 0) return true;

        int fullOctets = pref / 8;
        String[] ip = ipDestino.split("\\.");
        String[] net = base.split("\\.");

        for (int i = 0; i < fullOctets; i++) {
            if (!ip[i].equals(net[i])) return false;
        }
        return true;
    }

    public void imprimirEstadisticas() {
        System.out.println("========================================");
        System.out.println(" ESTADISTICAS DE LA TABLA DE RUTEO:");
        System.out.println(" - Total de rutas activas: " + tabla.size());
        System.out.println(" - Consultas exitosas: " + consultasExitosas);
        System.out.println(" - Consultas fallidas: " + consultasFallidas);
        System.out.println("========================================");
    }
}
