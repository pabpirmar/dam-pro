package mision05;

import java.util.Objects;

/**
 * Representa el perfil de progreso y nivel de un jugador.
 * @author pabpirmar
 * @version 1.0.1
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;

    /**
     * Crea un perfil de jugador en nivel 1 y con 0 puntos de experiencia.
     * @param nombre nombre del jugador
     * @throws IllegalArgumentException si el nombre es nulo o está vacío
     */
    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
        this.nivel = 1;
        this.experiencia = 0;
    }

    /**
     * Suma experiencia al perfil si la cantidad es positiva.
     * @param cantidad puntos de experiencia ganados
     */
    public void ganarExperiencia(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("XP no válida");
            return;
        }
        this.experiencia += cantidad;
    }

    /**
     * Aumenta un nivel y consume 100 puntos de experiencia si hay suficientes.
     */
    public void subirNivel() {
        if (this.experiencia < 100) {
            System.out.println("No se puede subir de nivel");
            return;
        }
        this.experiencia -= 100;
        this.nivel++;
        System.out.println("¡Has subido de nivel!");
    }

    /**
     * Muestra por pantalla los datos actuales del perfil.
     */
    public void mostrarPerfil() {
        System.out.println(this.nombre + " | Nivel: " + this.nivel + " | XP: " + this.experiencia);
    }

    @Override
    public String toString() {
        return this.nombre + " | Nivel: " + this.nivel + " | XP: " + this.experiencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PerfilJugador otro = (PerfilJugador) obj;
        return Objects.equals(this.nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre);
    }
}
