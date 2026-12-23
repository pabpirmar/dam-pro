
package ies.puerto.es.desafio9;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa un torneo compuesto por varias partidas.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Torneo {

    private final String identificador;
    private final List<Partida> elementos;

    /**
     * Crea un torneo con identificador aleatorio.
     */
    public Torneo() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un torneo con identificador.
     *
     * @param identificador String identificador del torneo
     */
    public Torneo(String identificador) {
        this(identificador, new Partida[0]);
    }

    /**
     * Crea un torneo con identificador y partidas iniciales.
     *
     * @param identificador String identificador del torneo
     * @param elementos Partida[] partidas iniciales del torneo
     */
    public Torneo(String identificador, Partida[] elementos) {
        this.identificador = identificador;
        this.elementos = new ArrayList<>();

        if (elementos != null) {
            for (Partida partida : elementos) {
                if (partida != null) {
                    agregar(partida);
                }
            }
        }
    }

    /**
     * Obtiene el identificador del torneo.
     *
     * @return String identificador del torneo
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene las partidas del torneo.
     *
     * @return Partida[] copia de las partidas almacenadas
     */
    public Partida[] getElementos() {
        return elementos.toArray(new Partida[0]);
    }

    /**
     * Agrega una partida si no existe otra con el mismo identificador.
     *
     * @param objeto Partida partida que se desea agregar
     * @return boolean true si se ha agregado correctamente
     */
    public boolean agregar(Partida objeto) {
        if (objeto == null || buscar(objeto.getIdentificador()) != null) {
            return false;
        }

        elementos.add(objeto);
        return true;
    }

    /**
     * Busca una partida por su identificador.
     *
     * @param identificador String identificador de la partida
     * @return Partida partida encontrada o null si no existe
     */
    public Partida buscar(String identificador) {
        if (identificador == null) {
            return null;
        }

        for (Partida partida : elementos) {
            if (identificador.equals(partida.getIdentificador())) {
                return partida;
            }
        }

        return null;
    }

    /**
     * Elimina una partida por su identificador.
     *
     * @param identificador String identificador de la partida
     * @return boolean true si se ha eliminado correctamente
     */
    public boolean eliminar(String identificador) {
        Partida partida = buscar(identificador);

        if (partida == null) {
            return false;
        }

        elementos.remove(partida);
        return true;
    }

    /**
     * Cuenta las partidas del torneo.
     *
     * @return int cantidad de partidas
     */
    public int contar() {
        return elementos.size();
    }

    /**
     * Calcula la suma de puntos de todas las partidas.
     *
     * @return long puntuación total del torneo
     */
    public long totalPuntos() {
        long lTotal = 0;

        for (Partida partida : elementos) {
            if (partida.getMarcador() != null) {
                lTotal += partida.getMarcador().getPuntos();
            }
        }

        return lTotal;
    }

    /**
     * Obtiene la puntuación máxima de las partidas.
     *
     * @return int puntuación máxima o cero si no hay partidas
     */
    public int maximo() {
        int iMaximo = 0;

        for (Partida partida : elementos) {
            if (partida.getMarcador() != null
                    && partida.getMarcador().getPuntos() > iMaximo) {
                iMaximo = partida.getMarcador().getPuntos();
            }
        }

        return iMaximo;
    }

    /**
     * Calcula la media de puntos por partida.
     *
     * @return double media de puntos o cero si no hay partidas
     */
    public double media() {
        if (elementos.isEmpty()) {
            return 0.0;
        }

        return (double) totalPuntos() / elementos.size();
    }

    /**
     * Compara dos torneos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Torneo)) {
            return false;
        }

        Torneo torneo = (Torneo) otro;
        return Objects.equals(identificador, torneo.identificador);
    }

    /**
     * Calcula el código hash del torneo.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del torneo.
     *
     * @return String representación textual del torneo
     */
    public String toString() {
        return "Torneo{identificador='" + identificador + "', elementos=" + elementos + "}";
    }
}
