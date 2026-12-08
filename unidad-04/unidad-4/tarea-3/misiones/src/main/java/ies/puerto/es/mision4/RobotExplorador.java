package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un robot explorador con bateria.
 * @author pabpirmar
 * @version 1.0.0
 */
public class RobotExplorador {

    private final String id;
    private int energia;
    private final int capacidad;

    /**
     * Crea un robot explorador con energia 10 de 10.
     */
    public RobotExplorador() {
        this(UUID.randomUUID().toString(), 10, 10);
    }

    /**
     * Crea un robot explorador con id especifico y energia 10 de 10.
     * @param id String del id del robot
     */
    public RobotExplorador(String id) {
        this(id, 10, 10);
    }

    /**
     * Crea un robot explorador con todos sus datos.
     * @param id String del id del robot
     * @param energia int de la energia inicial
     * @param capacidad int de la capacidad maxima de bateria
     */
    public RobotExplorador(String id, int energia, int capacidad) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva.");
        }
        if (energia < 0 || energia > capacidad) {
            throw new IllegalArgumentException("La energia debe estar entre 0 y la capacidad.");
        }
        this.id = id;
        this.energia = energia;
        this.capacidad = capacidad;
    }

    /**
     * Consume energia si hay suficiente disponible.
     * @param cantidad int de energia a consumir
     * @return boolean true si se consume, false si no alcanza
     */
    public boolean consumir(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if (cantidad > this.energia) {
            return false;
        }
        this.energia = this.energia - cantidad;
        return true;
    }

    /**
     * Recarga energia sin pasar de la capacidad maxima.
     * @param cantidad int de energia a recargar
     */
    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        this.energia = this.energia + cantidad;
        if (this.energia > this.capacidad) {
            this.energia = this.capacidad;
        }
    }

    /**
     * Devuelve el id del robot.
     * @return String del id del robot
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve la energia actual.
     * @return int de la energia actual
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Devuelve la capacidad maxima.
     * @return int de la capacidad maxima
     */
    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        RobotExplorador that = (RobotExplorador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "RobotExplorador{id='" + id + "', energia=" + energia + ", capacidad=" + capacidad + "}";
    }
}