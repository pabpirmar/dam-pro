package mision06;

import java.util.Objects;

/**
 * Representa una poción de curación con un número limitado de dosis.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Pocion {
    private final String nombre;
    private int dosis;

    /**
     * Crea una poción con un nombre válido y entre 1 y 5 dosis.
     * @param nombre nombre de la poción
     * @param dosis cantidad inicial de dosis (entre 1 y 5)
     * @throws IllegalArgumentException si el nombre está vacío o las dosis no están entre 1 y 5
     */
    public Pocion(String nombre, int dosis) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (dosis < 1 || dosis > 5) {
            throw new IllegalArgumentException("Dosis no válido");
        }
        this.nombre = nombre.trim();
        this.dosis = dosis;
    }

    /**
     * Consume una dosis de la poción para recuperar vida.
     * @return 25 puntos de vida si quedaban dosis, o 0 si está vacía
     */
    public int beber() {
        if (this.dosis == 0) {
            return 0;
        }
        this.dosis--;
        return 25;
    }

    @Override
    public String toString() {
        return this.nombre + " | dosis: " + this.dosis;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pocion otra = (Pocion) obj;
        return Objects.equals(this.nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre);
    }
}
