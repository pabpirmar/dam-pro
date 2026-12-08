package ies.puerto.es.mision5;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un cronometro de carrera contrarreloj.
 * @author pabpirmar
 * @version 1.0.0
 */
public class CronometroCarrera {

    private final String id;
    private int vueltas;
    private int mejorTiempo;

    /**
     * Crea un cronometro con 0 vueltas y mejor tiempo 0.
     */
    public CronometroCarrera() {
        this(UUID.randomUUID().toString(), 0, 0);
    }

    /**
     * Crea un cronometro con id especifico, 0 vueltas y mejor tiempo 0.
     * @param id String del id del cronometro
     */
    public CronometroCarrera(String id) {
        this(id, 0, 0);
    }

    /**
     * Crea un cronometro con todos sus datos.
     * @param id String del id del cronometro
     * @param vueltas int del numero de vueltas
     * @param mejorTiempo int del mejor tiempo en segundos
     */
    public CronometroCarrera(String id, int vueltas, int mejorTiempo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (vueltas < 0) {
            throw new IllegalArgumentException("Las vueltas no pueden ser negativas.");
        }
        if (vueltas == 0 && mejorTiempo != 0) {
            throw new IllegalArgumentException("Con 0 vueltas el mejor tiempo debe ser 0.");
        }
        if (vueltas > 0 && mejorTiempo <= 0) {
            throw new IllegalArgumentException("Con vueltas positivas el mejor tiempo debe ser positivo.");
        }
        this.id = id;
        this.vueltas = vueltas;
        this.mejorTiempo = mejorTiempo;
    }

    /**
     * Registra una vuelta y actualiza el mejor tiempo si es menor.
     * @param segundos int de los segundos de la vuelta
     */
    public void registrarVuelta(int segundos) {
        if (segundos <= 0) {
            throw new IllegalArgumentException("Los segundos deben ser positivos.");
        }
        if (this.vueltas == 0 || segundos < this.mejorTiempo) {
            this.mejorTiempo = segundos;
        }
        this.vueltas = this.vueltas + 1;
    }

    /**
     * Devuelve el id del cronometro.
     * @return String del id del cronometro
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el numero de vueltas.
     * @return int del numero de vueltas
     */
    public int getVueltas() {
        return vueltas;
    }

    /**
     * Devuelve el mejor tiempo registrado.
     * @return int del mejor tiempo en segundos
     */
    public int getMejorTiempo() {
        return mejorTiempo;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        CronometroCarrera that = (CronometroCarrera) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "CronometroCarrera{id='" + id + "', vueltas=" + vueltas + ", mejorTiempo=" + mejorTiempo + "}";
    }
}