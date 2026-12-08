package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un kart con control de velocidad.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Kart {

    private final String id;
    private String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     * Crea un kart basico por defecto.
     */
    public Kart() {
        this(UUID.randomUUID().toString(), "Kart básico", 0, 80);
    }

    /**
     * Crea un kart basico con un identificador.
     * @param id String del id del kart
     */
    public Kart(String id) {
        this(id, "Kart básico", 0, 80);
    }

    /**
     * Crea un kart con velocidad inicial 0 y velocidad maxima personalizada.
     * @param id String del id del kart
     * @param nombre String del nombre del kart
     * @param velocidadMaxima int de la velocidad maxima permitida
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id, nombre, 0, velocidadMaxima);
    }

    /**
     * Crea un kart con todos sus datos.
     * @param id String del id del kart
     * @param nombre String del nombre del kart
     * @param velocidad int de la velocidad inicial
     * @param velocidadMaxima int de la velocidad maxima permitida
     */
    public Kart(String id, String nombre, int velocidad, int velocidadMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni estar en blanco.");
        }
        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException("La velocidad maxima debe ser positiva.");
        }
        if (velocidad < 0 || velocidad > velocidadMaxima) {
            throw new IllegalArgumentException("La velocidad debe estar entre 0 y la maxima.");
        }
        this.id = id;
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.velocidadMaxima = velocidadMaxima;
    }

    /**
     * Aumenta la velocidad del kart sin pasar del maximo.
     * @param incremento int de la velocidad a sumar
     */
    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento debe ser positivo.");
        }
        this.velocidad = this.velocidad + incremento;
        if (this.velocidad > this.velocidadMaxima) {
            this.velocidad = this.velocidadMaxima;
        }
    }

    /**
     * Devuelve el id del kart.
     * @return String del id del kart
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el nombre del kart.
     * @return String del nombre del kart
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la velocidad actual.
     * @return int de la velocidad actual
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Devuelve la velocidad maxima.
     * @return int de la velocidad maxima
     */
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Kart kart = (Kart) otro;
        return Objects.equals(id, kart.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Kart{id='" + id + "', nombre='" + nombre + "', velocidad=" + velocidad + ", velocidadMaxima=" + velocidadMaxima + "}";
    }
}