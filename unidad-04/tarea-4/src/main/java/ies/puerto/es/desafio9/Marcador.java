
package ies.puerto.es.desafio9;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un marcador que almacena una puntuación.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Marcador {

    private final String identificador;
    private int puntos;

    /**
     * Crea un marcador con identificador aleatorio.
     */
    public Marcador() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un marcador con identificador y cero puntos.
     *
     * @param identificador String identificador del marcador
     */
    public Marcador(String identificador) {
        this(identificador, 0);
    }

    /**
     * Crea un marcador con identificador y puntuación inicial.
     *
     * @param identificador String identificador del marcador
     * @param puntos int puntuación inicial
     */
    public Marcador(String identificador, int puntos) {
        this.identificador = identificador;
        this.puntos = Math.max(0, puntos);
    }

    /**
     * Obtiene el identificador del marcador.
     *
     * @return String identificador del marcador
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene la puntuación actual.
     *
     * @return int puntos almacenados
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * Suma puntos al marcador.
     *
     * @param cantidad int cantidad de puntos que se desea sumar
     */
    public void sumar(int cantidad) {
        if (cantidad > 0) {
            puntos += cantidad;
        }
    }

    /**
     * Convierte una puntuación en texto.
     *
     * @param puntos int puntuación que se desea formatear
     * @return String puntuación seguida de la palabra puntos
     */
    public static String formatear(int puntos) {
        return puntos + (puntos == 1 ? " punto" : " puntos");
    }

    /**
     * Compara dos marcadores por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Marcador)) {
            return false;
        }

        Marcador marcador = (Marcador) otro;
        return Objects.equals(identificador, marcador.identificador);
    }

    /**
     * Calcula el código hash del marcador.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del marcador.
     *
     * @return String representación textual del marcador
     */
    public String toString() {
        return "Marcador{identificador='" + identificador + "', puntos=" + puntos + "}";
    }
}
