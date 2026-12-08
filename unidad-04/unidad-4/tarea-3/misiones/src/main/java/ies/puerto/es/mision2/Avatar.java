package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un avatar con coordenadas X e Y.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Avatar {

    private final String id;
    private String nombre;
    private int x;
    private int y;

    /**
     * Crea un avatar por defecto en (0, 0).
     */
    public Avatar() {
        this(UUID.randomUUID().toString(), "Avatar", 0, 0);
    }

    /**
     * Crea un avatar con id especifico en (0, 0).
     * @param id String del id del avatar
     */
    public Avatar(String id) {
        this(id, "Avatar", 0, 0);
    }

    /**
     * Crea un avatar con todos sus datos.
     * @param id String del id del avatar
     * @param nombre String del nombre del avatar
     * @param x int de la coordenada X inicial
     * @param y int de la coordenada Y inicial
     */
    public Avatar(String id, String nombre, int x, int y) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni estar en blanco.");
        }
        this.id = id;
        this.nombre = nombre;
        this.x = x;
        this.y = y;
    }

    /**
     * Mueve el avatar sumando desplazamientos enteros.
     * @param dx int del desplazamiento en X
     * @param dy int del desplazamiento en Y
     */
    public void mover(int dx, int dy) {
        this.x = this.x + dx;
        this.y = this.y + dy;
    }

    /**
     * Comprueba si dos avatares estan en la misma casilla.
     * @param otro Avatar con el que comparar posicion
     * @return boolean true si comparten coordenadas, false en caso contrario
     */
    public boolean comparteCasillaCon(Avatar otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El otro avatar no puede ser nulo.");
        }
        return this.x == otro.x && this.y == otro.y;
    }

    /**
     * Devuelve el id del avatar.
     * @return String del id del avatar
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el nombre del avatar.
     * @return String del nombre del avatar
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la coordenada X.
     * @return int de la coordenada X
     */
    public int getX() {
        return x;
    }

    /**
     * Devuelve la coordenada Y.
     * @return int de la coordenada Y
     */
    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Avatar avatar = (Avatar) otro;
        return Objects.equals(id, avatar.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Avatar{id='" + id + "', nombre='" + nombre + "', x=" + x + ", y=" + y + "}";
    }
}