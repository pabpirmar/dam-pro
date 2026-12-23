
package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una cerradura que se abre mediante un código.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Cerradura {

    private final String identificador;
    private final String codigo;
    private boolean abierta;

    /**
     * Crea una cerradura por defecto.
     */
    public Cerradura() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea una cerradura con un identificador.
     *
     * @param identificador String identificador de la cerradura
     */
    public Cerradura(String identificador) {
        this(identificador, "1234", false);
    }

    /**
     * Crea una cerradura con todos sus datos.
     *
     * @param identificador String identificador de la cerradura
     * @param codigo String código de apertura
     * @param bAbierta boolean estado inicial de la cerradura
     */
    public Cerradura(String identificador, String codigo, boolean bAbierta) {
        this.identificador = identificador;
        this.codigo = codigo;
        this.abierta = bAbierta;
    }

    /**
     * Devuelve el identificador.
     *
     * @return String identificador de la cerradura
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve el código.
     *
     * @return String código de apertura
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Indica si la cerradura está abierta.
     *
     * @return boolean true si está abierta
     */
    public boolean getAbierta() {
        return abierta;
    }

    /**
     * Intenta abrir la cerradura mediante un código.
     *
     * @param intento String código introducido
     * @return boolean true si se abre correctamente
     */
    public boolean intentarAbrir(String intento) {
        if (Objects.equals(codigo, intento)) {
            abierta = true;
            return true;
        }

        return false;
    }

    /**
     * Cierra la cerradura.
     */
    public void cerrar() {
        abierta = false;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Cerradura cerradura = (Cerradura) otro;
        return Objects.equals(identificador, cerradura.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Cerradura{" +
                "identificador='" + identificador + '\'' +
                ", codigo='" + codigo + '\'' +
                ", abierta=" + abierta +
                '}';
    }
}
