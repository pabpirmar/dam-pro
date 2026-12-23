
package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un depósito de combustible.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Deposito {

    private final String identificador;
    private final int capacidad;
    private int combustible;

    /**
     * Crea un depósito con identificador aleatorio,
     * capacidad 100 y combustible 100.
     */
    public Deposito() {
        this(UUID.randomUUID().toString(), 100, 100);
    }

    /**
     * Crea un depósito con valores predeterminados.
     *
     * @param identificador String identificador del depósito
     */
    public Deposito(String identificador) {
        this(identificador, 100, 100);
    }

    /**
     * Crea un depósito con capacidad y combustible iniciales.
     *
     * @param identificador String identificador del depósito
     * @param capacidad int capacidad máxima
     * @param combustible int combustible inicial
     */
    public Deposito(String identificador, int capacidad, int combustible) {
        this.identificador = identificador;
        this.capacidad = Math.max(0, capacidad);
        this.combustible = Math.max(0, Math.min(combustible, this.capacidad));
    }

    /**
     * Obtiene el identificador del depósito.
     *
     * @return String identificador del depósito
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene la capacidad máxima del depósito.
     *
     * @return int capacidad máxima
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Obtiene el combustible disponible.
     *
     * @return int cantidad de combustible
     */
    public int getCombustible() {
        return combustible;
    }

    /**
     * Consume una cantidad de combustible si hay suficiente.
     *
     * @param cantidad int cantidad que se desea consumir
     * @return boolean true si se ha podido consumir
     */
    public boolean consumir(int cantidad) {
        if (cantidad <= 0 || cantidad > combustible) {
            return false;
        }

        combustible -= cantidad;
        return true;
    }

    /**
     * Recarga el depósito sin superar su capacidad máxima.
     *
     * @param cantidad int cantidad de combustible que se añade
     */
    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            return;
        }

        combustible = Math.min(capacidad, combustible + cantidad);
    }

    /**
     * Compara dos depósitos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Deposito)) {
            return false;
        }

        Deposito depositoOtro = (Deposito) otro;
        return Objects.equals(identificador, depositoOtro.identificador);
    }

    /**
     * Calcula el código hash del depósito.
     *
     * @return int código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del depósito.
     *
     * @return String representación del depósito
     */
    @Override
    public String toString() {
        return "Deposito{" + "identificador='" + identificador + '\'' + ", capacidad=" + capacidad + ", combustible=" + combustible + '}';
    }
}
