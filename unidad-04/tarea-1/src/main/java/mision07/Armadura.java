package mision07;

import java.util.Objects;

/**
 * Representa una armadura que pierde resistencia al recibir golpes.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Armadura {
    private final String nombre;
    private int resistencia;

    /**
     * Crea una armadura con un nombre válido y una resistencia entre 0 y 100.
     * @param nombre nombre de la armadura
     * @param resistencia resistencia inicial (entre 0 y 100)
     * @throws IllegalArgumentException si el nombre está vacío o la resistencia está fuera del rango 0-100
     */
    public Armadura(String nombre, int resistencia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (resistencia < 0 || resistencia > 100) {
            throw new IllegalArgumentException("Resistencia no válido");
        }
        this.nombre = nombre.trim();
        this.resistencia = resistencia;
    }

    /**
     * Reduce la resistencia de la armadura en 20 puntos sin bajar de 0.
     * @return resistencia restante tras recibir el golpe
     */
    public int recibirGolpe() {
        this.resistencia = Math.max(0, this.resistencia - 20);
        return this.resistencia;
    }

    @Override
    public String toString() {
        return this.nombre + " | resistencia: " + this.resistencia;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Armadura otra = (Armadura) obj;
        return Objects.equals(this.nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre);
    }
}
