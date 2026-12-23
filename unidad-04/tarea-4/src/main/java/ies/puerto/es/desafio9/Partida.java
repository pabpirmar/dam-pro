
package ies.puerto.es.desafio9;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una partida con su propio marcador.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Partida {

    private final String identificador;
    private final Marcador marcador;

    /**
     * Crea una partida con identificador aleatorio.
     */
    public Partida() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea una partida con identificador y marcador nuevo.
     *
     * @param identificador String identificador de la partida
     */
    public Partida(String identificador) {
        this(identificador, new Marcador());
    }

    /**
     * Crea una partida con identificador y marcador.
     *
     * @param identificador String identificador de la partida
     * @param marcador Marcador marcador de la partida
     */
    public Partida(String identificador, Marcador marcador) {
        this.identificador = identificador;
        this.marcador = marcador;
    }

    /**
     * Obtiene el identificador de la partida.
     *
     * @return String identificador de la partida
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el marcador de la partida.
     *
     * @return Marcador marcador de la partida
     */
    public Marcador getMarcador() {
        return marcador;
    }

    /**
     * Suma puntos al marcador de la partida.
     *
     * @param cantidad int cantidad de puntos que se desea sumar
     */
    public void sumar(int cantidad) {
        if (marcador != null) {
            marcador.sumar(cantidad);
        }
    }

    /**
     * Compara dos partidas por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Partida)) {
            return false;
        }

        Partida partida = (Partida) otro;
        return Objects.equals(identificador, partida.identificador);
    }

    /**
     * Calcula el código hash de la partida.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información de la partida.
     *
     * @return String representación textual de la partida
     */
    public String toString() {
        return "Partida{identificador='" + identificador + "', marcador=" + marcador + "}";
    }
}
