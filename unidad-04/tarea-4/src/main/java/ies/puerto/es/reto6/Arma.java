
package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un arma que puede realizar disparos.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Arma {

    private final String identificador;
    private final int danio;
    private int municion;

    /**
     * Crea un arma con identificador aleatorio.
     */
    public Arma() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un arma con identificador.
     *
     * @param identificador String identificador del arma
     */
    public Arma(String identificador) {
        this(identificador, 10, 5);
    }

    /**
     * Crea un arma con todos sus datos.
     *
     * @param identificador String identificador del arma
     * @param danio int daño que causa el arma
     * @param municion int munición inicial del arma
     */
    public Arma(String identificador, int danio, int municion) {
        this.identificador = identificador;
        this.danio = Math.max(0, danio);
        this.municion = Math.max(0, municion);
    }

    /**
     * Obtiene el identificador del arma.
     *
     * @return String identificador del arma
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el daño del arma.
     *
     * @return int daño del arma
     */
    public int getDanio() {
        return danio;
    }

    /**
     * Obtiene la munición disponible.
     *
     * @return int cantidad de munición
     */
    public int getMunicion() {
        return municion;
    }

    /**
     * Realiza un disparo si queda munición.
     *
     * @return int daño causado o cero si no hay munición
     */
    public int disparar() {
        if (municion <= 0) {
            return 0;
        }

        municion--;
        return danio;
    }

    /**
     * Compara dos armas por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Arma)) {
            return false;
        }

        Arma arma = (Arma) otro;
        return Objects.equals(identificador, arma.identificador);
    }

    /**
     * Calcula el código hash del arma.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del arma.
     *
     * @return String representación textual del arma
     */
    public String toString() {
        return "Arma{identificador='" + identificador + "', danio=" + danio + ", municion=" + municion + "}";
    }
}
