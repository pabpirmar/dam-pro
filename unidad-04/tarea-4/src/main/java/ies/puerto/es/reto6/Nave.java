
package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una nave espacial con vida, arma y escudo.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Nave {

    private final String identificador;
    private int vida;
    private final Arma arma;
    private final Escudo escudo;

    /**
     * Crea una nave con identificador aleatorio.
     */
    public Nave() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea una nave con identificador.
     *
     * @param identificador String identificador de la nave
     */
    public Nave(String identificador) {
        this(identificador, 100, new Arma(), new Escudo());
    }

    /**
     * Crea una nave con todos sus datos.
     *
     * @param identificador String identificador de la nave
     * @param vida int vida inicial de la nave
     * @param arma Arma arma de la nave
     * @param escudo Escudo escudo de la nave
     */
    public Nave(String identificador, int vida, Arma arma, Escudo escudo) {
        this.identificador = identificador;
        this.vida = Math.max(0, vida);
        this.arma = arma;
        this.escudo = escudo;
    }

    /**
     * Obtiene el identificador de la nave.
     *
     * @return String identificador de la nave
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene la vida actual de la nave.
     *
     * @return int vida disponible
     */
    public int getVida() {
        return vida;
    }

    /**
     * Obtiene el arma de la nave.
     *
     * @return Arma arma de la nave
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Obtiene el escudo de la nave.
     *
     * @return Escudo escudo de la nave
     */
    public Escudo getEscudo() {
        return escudo;
    }

    /**
     * Realiza un disparo utilizando el arma.
     *
     * @return int daño causado por el disparo
     */
    public int disparar() {
        if (arma == null) {
            return 0;
        }

        return arma.disparar();
    }

    /**
     * Recibe un impacto y descuenta de la vida el daño no absorbido.
     *
     * @param impacto int fuerza del impacto recibido
     */
    public void recibirImpacto(int impacto) {
        if (impacto <= 0 || vida <= 0) {
            return;
        }

        int iDanio = impacto;

        if (escudo != null) {
            iDanio = escudo.absorber(impacto);
        }

        vida = Math.max(0, vida - iDanio);
    }

    /**
     * Compara dos naves por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Nave)) {
            return false;
        }

        Nave nave = (Nave) otro;
        return Objects.equals(identificador, nave.identificador);
    }

    /**
     * Calcula el código hash de la nave.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información de la nave.
     *
     * @return String representación textual de la nave
     */
    public String toString() {
        return "Nave{identificador='" + identificador + "', vida=" + vida + ", arma=" + arma + ", escudo=" + escudo + "}";
    }
}
