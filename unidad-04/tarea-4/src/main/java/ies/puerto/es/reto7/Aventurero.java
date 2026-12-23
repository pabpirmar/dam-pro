
package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un aventurero que puede recoger objetos.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Aventurero {

    private final String identificador;
    private final Inventario inventario;

    /**
     * Crea un aventurero con identificador e inventario aleatorios.
     */
    public Aventurero() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un aventurero con identificador.
     *
     * @param identificador String identificador del aventurero
     */
    public Aventurero(String identificador) {
        this(identificador, new Inventario());
    }

    /**
     * Crea un aventurero con identificador e inventario.
     *
     * @param identificador String identificador del aventurero
     * @param inventario Inventario inventario del aventurero
     */
    public Aventurero(String identificador, Inventario inventario) {
        this.identificador = identificador;
        this.inventario = inventario;
    }

    /**
     * Obtiene el identificador del aventurero.
     *
     * @return String identificador del aventurero
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el inventario del aventurero.
     *
     * @return Inventario inventario del aventurero
     */
    public Inventario getInventario() {
        return inventario;
    }

    /**
     * Intenta recoger un objeto y guardarlo en el inventario.
     *
     * @param objeto Objeto que se desea recoger
     * @return boolean true si el objeto se ha añadido correctamente
     */
    public boolean recoger(Objeto objeto) {
        if (inventario == null) {
            return false;
        }

        return inventario.agregar(objeto);
    }

    /**
     * Compara dos aventureros por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Aventurero)) {
            return false;
        }

        Aventurero aventurero = (Aventurero) otro;
        return Objects.equals(identificador, aventurero.identificador);
    }

    /**
     * Calcula el código hash del aventurero.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del aventurero.
     *
     * @return String representación textual del aventurero
     */
    public String toString() {
        return "Aventurero{identificador='" + identificador + "', inventario=" + inventario + "}";
    }
}
