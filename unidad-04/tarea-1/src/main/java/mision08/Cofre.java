package mision08;

import java.util.Objects;

/**
 * Representa un cofre que guarda monedas y solo permite recogerlas una vez.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Cofre {
    private final String nombre;
    private int monedas;
    private boolean abierto;

    /**
     * Crea un cofre cerrado con un nombre válido y una cantidad positiva de monedas.
     * @param nombre nombre del cofre
     * @param monedas cantidad de monedas que contiene (mayor que 0)
     * @throws IllegalArgumentException si el nombre está vacío o las monedas no son positivas
     */
    public Cofre(String nombre, int monedas) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }
        if (monedas <= 0) {
            throw new IllegalArgumentException("Monedas no válido");
        }
        this.nombre = nombre.trim();
        this.monedas = monedas;
        this.abierto = false;
    }

    /**
     * Abre el cofre para recoger sus monedas si aún no ha sido abierto.
     * @return cantidad de monedas del cofre la primera vez, o 0 si ya estaba abierto
     */
    public int abrir() {
        if (this.abierto) {
            return 0;
        }
        this.abierto = true;
        return this.monedas;
    }

    @Override
    public String toString() {
        return this.nombre + " | monedas: " + this.monedas + " | abierto: " + this.abierto;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cofre otro = (Cofre) obj;
        return Objects.equals(this.nombre, otro.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nombre);
    }
}
