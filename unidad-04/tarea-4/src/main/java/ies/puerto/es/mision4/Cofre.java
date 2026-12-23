
package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un cofre que contiene un tesoro protegido por una cerradura.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Cofre {

    private final String identificador;
    private final Cerradura cerradura;
    private int tesoro;

    /**
     * Crea un cofre por defecto.
     */
    public Cofre() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un cofre con un identificador.
     *
     * @param identificador String identificador del cofre
     */
    public Cofre(String identificador) {
        this(identificador, new Cerradura(), 100);
    }

    /**
     * Crea un cofre con todos sus datos.
     *
     * @param identificador String identificador del cofre
     * @param cerradura Cerradura cerradura del cofre
     * @param iTesoro int cantidad de tesoro
     */
    public Cofre(String identificador, Cerradura cerradura, int iTesoro) {
        this.identificador = identificador;
        this.cerradura = cerradura;
        this.tesoro = iTesoro;
    }

    /**
     * Devuelve el identificador.
     *
     * @return String identificador del cofre
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve la cerradura.
     *
     * @return Cerradura cerradura del cofre
     */
    public Cerradura getCerradura() {
        return cerradura;
    }

    /**
     * Devuelve la cantidad de tesoro.
     *
     * @return int cantidad de tesoro
     */
    public int getTesoro() {
        return tesoro;
    }

    /**
     * Intenta abrir el cofre utilizando el código.
     *
     * @param intento String código introducido
     * @return boolean true si se abre correctamente
     */
    public boolean abrir(String intento) {
        return cerradura.intentarAbrir(intento);
    }

    /**
     * Recoge el tesoro si el cofre está abierto.
     *
     * @return int cantidad de tesoro recogida
     */
    public int recoger() {
        if (!cerradura.getAbierta()) {
            return 0;
        }

        int iCantidad = tesoro;
        tesoro = 0;
        cerradura.cerrar();

        return iCantidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Cofre cofre = (Cofre) otro;
        return Objects.equals(identificador, cofre.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Cofre{" +
                "identificador='" + identificador + '\'' + ", cerradura=" + cerradura + ", tesoro=" + tesoro + '}';
    }
}
