package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un guerrero con un arma.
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
     * @param sIdentificador String identificador del guerrero
     */
    public Guerrero(String sIdentificador) {
        this(sIdentificador, "Guerrero", new Arma());
    }

    /**
     * Crea un guerrero con todos sus datos.
     * @param sIdentificador String identificador del guerrero
     * @param sNombre String nombre del guerrero
     * @param arma Arma arma del guerrero
     * @throws IllegalArgumentException si el identificador o el nombre no son válidos
     * @throws NullPointerException si el arma es nula
     */
    public Guerrero(String sIdentificador, String sNombre, Arma arma) {
        if (sIdentificador == null || sIdentificador.isBlank()) {
            throw new IllegalArgumentException("Identificador no válido");
        }
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }

        this.identificador = sIdentificador;
        this.nombre = sNombre;
        this.arma = Objects.requireNonNull(arma);
    }

    /**
     * Devuelve el identificador.
     * @return String identificador del guerrero
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve el nombre.
     * @return String nombre del guerrero
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el arma.
     * @return Arma arma del guerrero
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Cambia el nombre del guerrero.
     * @param sNombre String nuevo nombre
     * @throws IllegalArgumentException si el nombre no es válido
     */
    public void setNombre(String sNombre) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }

        this.nombre = sNombre;
    }

    /**
     * Ataca usando su arma.
     * @return int daño realizado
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