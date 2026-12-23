
package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un producto que puede comprar un jugador.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Producto {

    private final String identificador;
    private String nombre;
    private final int precio;

    /**
     * Crea un producto con identificador aleatorio.
     */
    public Producto() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un producto con identificador.
     *
     * @param identificador String identificador del producto
     */
    public Producto(String identificador) {
        this(identificador, "Producto", 0);
    }

    /**
     * Crea un producto con todos sus datos.
     *
     * @param identificador String identificador del producto
     * @param nombre String nombre del producto
     * @param precio int precio del producto
     */
    public Producto(String identificador, String nombre, int precio) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.precio = Math.max(0, precio);
    }

    /**
     * Obtiene el identificador del producto.
     *
     * @return String identificador del producto
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return String nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio del producto.
     *
     * @return int precio del producto
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Modifica el nombre del producto.
     *
     * @param nombre String nuevo nombre del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Compara dos productos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Producto)) {
            return false;
        }

        Producto producto = (Producto) otro;
        return Objects.equals(identificador, producto.identificador);
    }

    /**
     * Calcula el código hash del producto.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del producto.
     *
     * @return String representación textual del producto
     */
    public String toString() {
        return "Producto{identificador='" + identificador + "', nombre='" + nombre + "', precio=" + precio + "}";
    }
}
