package ies.puerto.es.mision6;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un personaje con barra de vida.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Personaje {

    private final String id;
    private String nombre;
    private int vida;
    private final int vidaMaxima;

    /**
     * Crea un personaje con vida 100 de 100.
     */
    public Personaje() {
        this(UUID.randomUUID().toString(), "Personaje", 100, 100);
    }

    /**
     * Crea un personaje con id especifico y vida 100 de 100.
     * @param id String del id del personaje
     */
    public Personaje(String id) {
        this(id, "Personaje", 100, 100);
    }

    /**
     * Crea un personaje con vida completa segun su maximo.
     * @param id String del id del personaje
     * @param nombre String del nombre del personaje
     * @param vidaMaxima int de la vida maxima
     */
    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    /**
     * Crea un personaje con todos sus datos.
     * @param id String del id del personaje
     * @param nombre String del nombre del personaje
     * @param vida int de la vida inicial
     * @param vidaMaxima int de la vida maxima
     */
    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni estar en blanco.");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida maxima debe ser positiva.");
        }
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("La vida debe estar entre 0 y la maxima.");
        }
        this.id = id;
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vidaMaxima;
    }

    /**
     * Resta puntos de vida sin bajar de 0.
     * @param puntos int de dano recibido
     */
    public void recibirDanio(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("El danio debe ser positivo.");
        }
        this.vida = this.vida - puntos;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    /**
     * Suma puntos de vida sin pasar del maximo si el personaje sigue con vida.
     * @param puntos int de vida a curar
     * @return boolean true si se cura, false si la vida estaba en 0
     */
    public boolean curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("La curacion debe ser positiva.");
        }
        if (this.vida == 0) {
            return false;
        }
        this.vida = this.vida + puntos;
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        }
        return true;
    }

    /**
     * Devuelve el id del personaje.
     * @return String del id del personaje
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el nombre del personaje.
     * @return String del nombre del personaje
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la vida actual.
     * @return int de la vida actual
     */
    public int getVida() {
        return vida;
    }

    /**
     * Devuelve la vida maxima.
     * @return int de la vida maxima
     */
    public int getVidaMaxima() {
        return vidaMaxima;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Personaje that = (Personaje) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Personaje{id='" + id + "', nombre='" + nombre + "', vida=" + vida + ", vidaMaxima=" + vidaMaxima + "}";
    }
}
