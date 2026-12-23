
package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa el motor de una nave espacial.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Motor {

    private final String identificador;
    private boolean encendido;

    /**
     * Crea un motor con identificador aleatorio y apagado.
     */
    public Motor() {
        this(UUID.randomUUID().toString(), false);
    }

    /**
     * Crea un motor con identificador y apagado.
     *
     * @param identificador String identificador del motor
     */
    public Motor(String identificador) {
        this(identificador, false);
    }

    /**
     * Crea un motor indicando su estado inicial.
     *
     * @param identificador String identificador del motor
     * @param encendido boolean estado inicial del motor
     */
    public Motor(String identificador, boolean encendido) {
        this.identificador = identificador;
        this.encendido = encendido;
    }

    /**
     * Obtiene el identificador del motor.
     *
     * @return String identificador del motor
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Consulta si el motor está encendido.
     *
     * @return boolean true si está encendido
     */
    public boolean getEncendido() {
        return encendido;
    }

    /**
     * Enciende el motor.
     */
    public void encender() {
        encendido = true;
    }

    /**
     * Apaga el motor.
     */
    public void apagar() {
        encendido = false;
    }

    /**
     * Compara dos motores por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Motor)) {
            return false;
        }

        Motor motorOtro = (Motor) otro;
        return Objects.equals(identificador, motorOtro.identificador);
    }

    /**
     * Calcula el código hash del motor.
     *
     * @return int código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del motor.
     *
     * @return String representación del motor
     */
    @Override
    public String toString() {
        return "Motor{" + "identificador='" + identificador + '\'' + ", encendido=" + encendido + '}';
    }
}
