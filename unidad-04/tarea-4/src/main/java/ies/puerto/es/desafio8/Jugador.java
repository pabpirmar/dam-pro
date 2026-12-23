
package ies.puerto.es.desafio8;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa a un jugador con un identificador y una puntuación.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Jugador {

    private final String identificador;
    private int puntos;

    /**
     * Crea un jugador con identificador aleatorio.
     */
    public Jugador() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un jugador con identificador y cero puntos.
     *
     * @param identificador String identificador del jugador
     */
    public Jugador(String identificador) {
        this(identificador, 0);
    }

    /**
     * Crea un jugador con identificador y puntuación inicial.
     *
     * @param identificador String identificador del jugador
     * @param puntos int puntuación inicial
     */
    public Jugador(String identificador, int puntos) {
        this.identificador = identificador;
        this.puntos = Math.max(0, puntos);
    }

    /**
     * Obtiene el identificador del jugador.
     *
     * @return String identificador del jugador
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene los puntos del jugador.
     *
     * @return int puntuación del jugador
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * Suma puntos a la puntuación del jugador.
     *
     * @param cantidad int cantidad de puntos que se desea sumar
     */
    public void sumar(int cantidad) {
        if (cantidad > 0) {
            puntos += cantidad;
        }
    }

    /**
     * Compara dos jugadores por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Jugador)) {
            return false;
        }

        Jugador jugador = (Jugador) otro;
        return Objects.equals(identificador, jugador.identificador);
    }

    /**
     * Calcula el código hash del jugador.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del jugador.
     *
     * @return String representación textual del jugador
     */
    public String toString() {
        return "Jugador{identificador='" + identificador + "', puntos=" + puntos + "}";
    }
}
