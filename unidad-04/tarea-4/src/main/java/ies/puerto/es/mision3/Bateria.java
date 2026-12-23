
package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una batería con capacidad y energía disponible.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Bateria {

    private final String identificador;
    private final int capacidad;
    private int energia;

    /**
     * Crea una batería por defecto.
     */
    public Bateria() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea una batería con un identificador.
     *
     * @param identificador String identificador de la batería
     */
    public Bateria(String identificador) {
        this(identificador, 100, 100);
    }

    /**
     * Crea una batería con todos sus datos.
     *
     * @param identificador String identificador de la batería
     * @param iCapacidad int capacidad máxima
     * @param iEnergia int energía inicial
     */
    public Bateria(String identificador, int iCapacidad, int iEnergia) {
        this.identificador = identificador;
        this.capacidad = iCapacidad;
        this.energia = iEnergia;
    }

    /**
     * Devuelve el identificador.
     *
     * @return String identificador de la batería
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve la capacidad.
     *
     * @return int capacidad máxima
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Devuelve la energía disponible.
     *
     * @return int energía actual
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Consume una cantidad de energía.
     *
     * @param iCantidad int cantidad de energía que se consume
     * @return boolean true si se pudo consumir
     */
    public boolean consumir(int iCantidad) {
        if (iCantidad <= 0 || iCantidad > energia) {
            return false;
        }

        energia -= iCantidad;
        return true;
    }

    /**
     * Recarga la batería sin superar su capacidad.
     *
     * @param iCantidad int cantidad de energía que se recarga
     */
    public void recargar(int iCantidad) {
        if (iCantidad > 0) {
            energia = Math.min(capacidad, energia + iCantidad);
        }
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Bateria bateria = (Bateria) otro;
        return Objects.equals(identificador, bateria.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Bateria{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", energia=" + energia +
                '}';
    }
}
