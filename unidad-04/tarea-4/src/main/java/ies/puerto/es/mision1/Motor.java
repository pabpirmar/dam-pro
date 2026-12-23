
package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa el motor de un kart.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Motor {

    private final String identificador;
    private final int velocidadMaxima;
    private int velocidad;

    /**
     * Crea un motor con valores por defecto.
     */
    public Motor() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un motor con un identificador y valores por defecto.
     * @param sIdentificador String identificador del motor
     */
    public Motor(String sIdentificador) {
        this(sIdentificador, 80, 0);
    }

    /**
     * Crea un motor con todos sus atributos.
     * @param sIdentificador String identificador del motor
     * @param iVelocidadMaxima int velocidad máxima
     * @param iVelocidad int velocidad inicial
     * @throws IllegalArgumentException si algún valor no es válido
     */
    public Motor(String sIdentificador, int iVelocidadMaxima, int iVelocidad) {
        if (sIdentificador == null || sIdentificador.isBlank()) {
            throw new IllegalArgumentException("Identificador no válido");
        }
        if (iVelocidadMaxima <= 0 || iVelocidad < 0 || iVelocidad > iVelocidadMaxima) {
            throw new IllegalArgumentException("Velocidad no válida");
        }

        this.identificador = sIdentificador;
        this.velocidadMaxima = iVelocidadMaxima;
        this.velocidad = iVelocidad;
    }

    /**
     * Obtiene el identificador del motor.
     * @return String identificador del motor
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene la velocidad máxima del motor.
     * @return int velocidad máxima
     */
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    /**
     * Obtiene la velocidad actual del motor.
     * @return int velocidad actual
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Aumenta la velocidad sin superar el máximo.
     * @param iCantidad int cantidad que se quiere acelerar
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void acelerar(int iCantidad) {
        if (iCantidad <= 0) {
            throw new IllegalArgumentException("Cantidad no válida");
        }

        if (iCantidad > velocidadMaxima - velocidad) {
            velocidad = velocidadMaxima;
        } else {
            velocidad += iCantidad;
        }
    }

    /**
     * Reduce la velocidad sin bajar de cero.
     * @param iCantidad int cantidad que se quiere frenar
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void frenar(int iCantidad) {
        if (iCantidad <= 0) {
            throw new IllegalArgumentException("Cantidad no válida");
        }

        if (iCantidad > velocidad) {
            velocidad = 0;
        } else {
            velocidad -= iCantidad;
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
        Motor motor = (Motor) otro;
        return Objects.equals(identificador, motor.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Motor{" +
                "identificador='" + identificador + '\'' +
                ", velocidadMaxima=" + velocidadMaxima +
                ", velocidad=" + velocidad +
                '}';
    }
}
