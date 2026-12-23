
package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un escudo que absorbe impactos.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Escudo {

    private final String identificador;
    private int resistencia;

    /**
     * Crea un escudo con identificador aleatorio.
     */
    public Escudo() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un escudo con identificador.
     *
     * @param identificador String identificador del escudo
     */
    public Escudo(String identificador) {
        this(identificador, 50);
    }

    /**
     * Crea un escudo con identificador y resistencia.
     *
     * @param identificador String identificador del escudo
     * @param resistencia int resistencia inicial del escudo
     */
    public Escudo(String identificador, int resistencia) {
        this.identificador = identificador;
        this.resistencia = Math.max(0, resistencia);
    }

    /**
     * Obtiene el identificador del escudo.
     *
     * @return String identificador del escudo
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene la resistencia disponible.
     *
     * @return int resistencia actual
     */
    public int getResistencia() {
        return resistencia;
    }

    /**
     * Absorbe un impacto utilizando la resistencia disponible.
     *
     * @param impacto int fuerza del impacto recibido
     * @return int daño que no ha podido absorber el escudo
     */
    public int absorber(int impacto) {
        if (impacto <= 0) {
            return 0;
        }

        int iAbsorbido = Math.min(resistencia, impacto);
        resistencia -= iAbsorbido;

        return impacto - iAbsorbido;
    }

    /**
     * Compara dos escudos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Escudo)) {
            return false;
        }

        Escudo escudo = (Escudo) otro;
        return Objects.equals(identificador, escudo.identificador);
    }

    /**
     * Calcula el código hash del escudo.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del escudo.
     *
     * @return String representación textual del escudo
     */
    public String toString() {
        return "Escudo{identificador='" + identificador
                + "', resistencia=" + resistencia + "}";
    }
}
