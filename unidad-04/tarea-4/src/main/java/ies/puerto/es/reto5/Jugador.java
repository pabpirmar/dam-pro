
package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa a un jugador que puede comprar productos utilizando su monedero.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Jugador {

    private final String identificador;
    private String nombre;
    private final Monedero monedero;

    /**
     * Crea un jugador con identificador aleatorio.
     */
    public Jugador() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un jugador con identificador.
     *
     * @param identificador String identificador del jugador
     */
    public Jugador(String identificador) {
        this(identificador, "Jugador", new Monedero());
    }

    /**
     * Crea un jugador con todos sus datos.
     *
     * @param identificador String identificador del jugador
     * @param nombre String nombre del jugador
     * @param monedero Monedero monedero del jugador
     */
    public Jugador(String identificador, String nombre, Monedero monedero) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.monedero = monedero;
    }

    /**
     * Obtiene el identificador del jugador.
     *
     * @return String identificador del jugador
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return String nombre del jugador
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el monedero del jugador.
     *
     * @return Monedero monedero del jugador
     */
    public Monedero getMonedero() {
        return monedero;
    }

    /**
     * Modifica el nombre del jugador.
     *
     * @param nombre String nuevo nombre del jugador
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Intenta comprar un producto utilizando el saldo del monedero.
     *
     * @param producto Producto producto que se desea comprar
     * @return boolean true si la compra se ha realizado correctamente
     */
    public boolean comprar(Producto producto) {
        if (producto == null || monedero == null) {
            return false;
        }

        return monedero.gastar(producto.getPrecio());
    }

    /**
     * Compara dos jugadores por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Jugador)) {
            return false;
        }

        Jugador jugador = (Jugador) otro;
        return Objects.equals(identificador, jugador.identificador);
    }

    /**
     * Calcula el código hash del jugador.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del jugador.
     *
     * @return String representación textual del jugador
     */
    public String toString() {
        return "Jugador{identificador='" + identificador + "', nombre='" + nombre + "', monedero=" + monedero + "}";
    }
}
