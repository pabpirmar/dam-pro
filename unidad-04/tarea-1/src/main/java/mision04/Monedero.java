package mision04;

import java.util.Objects;

/**
 * Representa el monedero de un jugador dentro del videojuego.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Monedero {
    private String propietario;
    private int monedas;

    /**
     * Crea un monedero con un propietario válido y 100 monedas iniciales.
     * @param propietario nombre del dueño del monedero
     * @throws IllegalArgumentException si el propietario es nulo o está vacío
     */
    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede estar vacío");
        }
        this.propietario = propietario.trim();
        this.monedas = 100;
    }

    /**
     * Añade monedas al monedero si la cantidad es positiva.
     * @param cantidad monedas a sumar
     */
    public void ganarMonedas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad no válida");
            return;
        }
        this.monedas += cantidad;
    }

    /**
     * Resta monedas del monedero si la cantidad es positiva y hay saldo suficiente.
     * @param cantidad monedas a gastar
     */
    public void gastarMonedas(int cantidad) {
        if (cantidad <= 0 || cantidad > this.monedas) {
            System.out.println("Compra rechazada");
            return;
        }
        this.monedas -= cantidad;
    }

    /**
     * Consulta la cantidad actual de monedas en el monedero.
     * @return saldo actual de monedas
     */
    public int getMonedas() {
        return this.monedas;
    }

    @Override
    public String toString() {
        return this.propietario + " | Monedas: " + this.monedas;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Monedero otro = (Monedero) obj;
        return Objects.equals(this.propietario, otro.propietario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.propietario);
    }
}
