
package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un guerrero que utiliza un arma.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Guerrero {

    private final String identificador;
    private String nombre;
    private final Arma arma;

    /**
     * Crea un guerrero por defecto.
     */
    public Guerrero() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un guerrero con un identificador.
     *
     * @param identificador String identificador del guerrero
     */
    public Guerrero(String identificador) {
        this(identificador, "Guerrero", new Arma());
    }

    /**
     * Crea un guerrero con todos sus datos.
     *
     * @param identificador String identificador del guerrero
     * @param nombre String nombre del guerrero
     * @param arma Arma arma del guerrero
     */
    public Guerrero(String identificador, String nombre, Arma arma) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.arma = arma;
    }

    /**
     * Devuelve el identificador.
     *
     * @return String identificador del guerrero
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve el nombre.
     *
     * @return String nombre del guerrero
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el arma.
     *
     * @return Arma arma del guerrero
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Modifica el nombre del guerrero.
     *
     * @param nombre String nuevo nombre del guerrero
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Ejecuta un ataque utilizando el arma.
     *
     * @return int daño realizado por el guerrero
     */
    public int atacar() {
        return arma.atacar();
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Guerrero guerrero = (Guerrero) otro;
        return Objects.equals(identificador, guerrero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Guerrero{" + "identificador='" + identificador + '\'' + ", nombre='" + nombre + '\'' + ", arma=" + arma + '}';
    }
}
