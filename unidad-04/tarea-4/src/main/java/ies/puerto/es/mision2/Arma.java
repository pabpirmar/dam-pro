package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un arma con daño y durabilidad.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Arma {

    private final String identificador;
    private final int danio;
    private int durabilidad;

    /**
     * Crea un arma por defecto.
     */
    public Arma() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un arma con un identificador.
     * @param sIdentificador String identificador del arma
     */
    public Arma(String sIdentificador) {
        this(sIdentificador, 20, 3);
    }

    /**
     * Crea un arma con todos sus datos.
     * @param sIdentificador String identificador del arma
     * @param iDanio int daño del arma
     * @param iDurabilidad int durabilidad del arma
     * @throws IllegalArgumentException si algún valor no es válido
     */
    public Arma(String sIdentificador, int iDanio, int iDurabilidad) {
        if (sIdentificador == null || sIdentificador.isBlank()) {
            throw new IllegalArgumentException("Identificador no válido");
        }
        if (iDanio <= 0 || iDurabilidad < 0) {
            throw new IllegalArgumentException("Valores no válidos");
        }

        this.identificador = sIdentificador;
        this.danio = iDanio;
        this.durabilidad = iDurabilidad;
    }

    /**
     * Devuelve el identificador.
     * @return String identificador del arma
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve el daño.
     * @return int daño del arma
     */
    public int getDanio() {
        return danio;
    }

    /**
     * Devuelve la durabilidad.
     * @return int durabilidad del arma
     */
    public int getDurabilidad() {
        return durabilidad;
    }

    /**
     * Ataca y gasta uno de durabilidad.
     * @return int daño realizado o 0 si está rota
     */
    public int atacar() {
        if (durabilidad == 0) {
            return 0;
        }

        durabilidad--;
        return danio;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Arma arma = (Arma) otro;
        return Objects.equals(identificador, arma.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Arma{" +
                "identificador='" + identificador + '\'' + ", danio=" + danio + ", durabilidad=" + durabilidad + '}';
    }
}