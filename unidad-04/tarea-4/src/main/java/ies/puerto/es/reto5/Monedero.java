
package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa el monedero de un jugador.
 * Permite consultar el saldo y realizar gastos.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Monedero {

    private final String identificador;
    private int saldo;

    /**
     * Crea un monedero con identificador aleatorio y saldo inicial cero.
     */
    public Monedero() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un monedero con identificador y saldo inicial cero.
     *
     * @param identificador String identificador del monedero
     */
    public Monedero(String identificador) {
        this(identificador, 0);
    }

    /**
     * Crea un monedero con identificador y saldo inicial.
     *
     * @param identificador String identificador del monedero
     * @param saldo int saldo inicial del monedero
     */
    public Monedero(String identificador, int saldo) {
        this.identificador = identificador;
        this.saldo = Math.max(0, saldo);
    }

    /**
     * Obtiene el identificador del monedero.
     *
     * @return String identificador del monedero
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el saldo disponible.
     *
     * @return int saldo actual
     */
    public int getSaldo() {
        return saldo;
    }

    /**
     * Descuenta una cantidad del saldo si hay dinero suficiente.
     *
     * @param cantidad int cantidad que se desea gastar
     * @return boolean true si se ha realizado el gasto
     */
    public boolean gastar(int cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }

        saldo -= cantidad;
        return true;
    }

    /**
     * Compara dos monederos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Monedero)) {
            return false;
        }

        Monedero monedero = (Monedero) otro;
        return Objects.equals(identificador, monedero.identificador);
    }

    /**
     * Calcula el código hash del monedero.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del monedero.
     *
     * @return String representación textual del monedero
     */
    public String toString() {
        return "Monedero{identificador='" + identificador + "', saldo=" + saldo + "}";
    }
}
