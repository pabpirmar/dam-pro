
package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un objeto que puede guardarse en un inventario.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Objeto {

    private final String identificador;
    private String nombre;

    /**
     * Crea un objeto con identificador aleatorio.
     */
    public Objeto() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un objeto con identificador.
     *
     * @param identificador String identificador del objeto
     */
    public Objeto(String identificador) {
        this(identificador, "Objeto");
    }

    /**
     * Crea un objeto con identificador y nombre.
     *
     * @param identificador String identificador del objeto
     * @param nombre String nombre del objeto
     */
    public Objeto(String identificador, String nombre) {
        this.identificador = identificador;
        this.nombre = nombre;
    }

    /**
     * Obtiene el identificador del objeto.
     *
     * @return String identificador del objeto
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el nombre del objeto.
     *
     * @return String nombre del objeto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del objeto.
     *
     * @param nombre String nuevo nombre del objeto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Compara dos objetos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Objeto)) {
            return false;
        }

        Objeto objeto = (Objeto) otro;
        return Objects.equals(identificador, objeto.identificador);
    }

    /**
     * Calcula el código hash del objeto.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del objeto.
     *
     * @return String representación textual del objeto
     */
    public String toString() {
        return "Objeto{identificador='" + identificador + "', nombre='" + nombre + "'}";
    }
}
