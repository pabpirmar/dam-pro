package ies.puerto.es.mision7;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un monedero con saldo no negativo.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Monedero {

    private final String id;
    private int saldo;

    /**
     * Crea un monedero vacio con saldo 0.
     */
    public Monedero() {
        this(UUID.randomUUID().toString(), 0);
    }

    /**
     * Crea un monedero con id especifico y saldo 0.
     * @param id String del id del monedero
     */
    public Monedero(String id) {
        this(id, 0);
    }

    /**
     * Crea un monedero con todos sus datos.
     * @param id String del id del monedero
     * @param saldo int del saldo inicial
     */
    public Monedero(String id, int saldo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo.");
        }
        this.id = id;
        this.saldo = saldo;
    }

    /**
     * Anade monedas al saldo.
     * @param cantidad int de monedas a anadir
     */
    public void anadir(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        this.saldo = this.saldo + cantidad;
    }

    /**
     * Gasta monedas si hay saldo suficiente.
     * @param cantidad int de monedas a gastar
     * @return boolean true si se gasta, false si no hay saldo suficiente
     */
    public boolean gastar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if (cantidad > this.saldo) {
            return false;
        }
        this.saldo = this.saldo - cantidad;
        return true;
    }

    /**
     * Devuelve el id del monedero.
     * @return String del id del monedero
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el saldo actual.
     * @return int del saldo actual
     */
    public int getSaldo() {
        return saldo;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Monedero that = (Monedero) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Monedero{id='" + id + "', saldo=" + saldo + "}";
    }
}
