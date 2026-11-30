package mision03;

import java.util.Objects;

/**
 * Representa a un jugador dentro del videojuego.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Jugador {
    String nombre;
    int vida;

    /**
     * Crea un jugador con un nombre válido y 100 puntos de vida iniciales.
     * @param nombre nombre del jugador
     * @throws IllegalArgumentException si el nombre es nulo o está vacío
     */
    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
        this.vida = 100;
    }

    /**
     * Resta puntos de vida al jugador al recibir un ataque.
     * @param cantidad puntos de daño recibidos
     */
    public void recibirDanio(int cantidad) {
        this.vida -= cantidad;
    }

    /**
     * Suma puntos de vida al jugador al usar una poción o curarse.
     * @param cantidad puntos de vida recuperados
     */
    public void curar(int cantidad) {
        this.vida += cantidad;
    }

    /**
     * Muestra por pantalla la vida actual del jugador.
     */
    public void mostrarVida() {
        System.out.println("Vida: " + this.vida);
    }

    @Override
    public String toString() {
        return this.nombre + " | Vida: " + this.vida;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Jugador otro = (Jugador) obj;
        return Objects.equals(this.nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre);
    }
}
