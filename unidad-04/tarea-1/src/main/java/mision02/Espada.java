package mision02;

import java.util.Objects;

/**
 * Espada del videojuego.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Espada {
    String nombre;
    String material;
    int danio;

    /**
     * Crea una espada validando sus datos.
     * @param nombre nombre de la espada
     * @param material material de fabricación
     * @param danio puntos de daño
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Espada(String nombre, String material, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("El material no puede estar vacío");
        }
        if (danio <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        this.nombre = nombre;
        this.material = material;
        this.danio = danio;
    }

    /**
     * Muestra la información de la espada.
     */
    public void mostrarInformacion() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return nombre + " - " + material + " - " + danio + " de daño";
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (objeto == null || getClass() != objeto.getClass()) return false;
        Espada otraEspada = (Espada) objeto;
        return Objects.equals(nombre, otraEspada.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}

