
package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un kart que utiliza un motor para acelerar y frenar.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Kart {

    private final String identificador;
    private String nombre;
    private final Motor motor;

    /**
     * Crea un kart con valores por defecto.
     */
    public Kart() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un kart con un identificador y valores por defecto.
     * @param sIdentificador String identificador del kart
     */
    public Kart(String sIdentificador) {
        this(sIdentificador, "Kart básico", new Motor());
    }

    /**
     * Crea un kart con todos sus atributos.
     * @param sIdentificador String identificador del kart
     * @param sNombre String nombre del kart
     * @param motor Motor motor del kart
     * @throws IllegalArgumentException si el identificador o el nombre no son válidos
     * @throws NullPointerException si el motor es nulo
     */
    public Kart(String sIdentificador, String sNombre, Motor motor) {
        if (sIdentificador == null || sIdentificador.isBlank()) {
            throw new IllegalArgumentException("Identificador no válido");
        }
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }

        this.identificador = sIdentificador;
        this.nombre = sNombre;
        this.motor = Objects.requireNonNull(motor);
    }

    /**
     * Obtiene el identificador del kart.
     * @return String identificador del kart
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el nombre del kart.
     * @return String nombre del kart
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el motor del kart.
     * @return Motor motor del kart
     */
    public Motor getMotor() {
        return motor;
    }

    /**
     * Cambia el nombre del kart.
     * @param sNombre String nuevo nombre del kart
     * @throws IllegalArgumentException si el nombre no es válido
     */
    public void setNombre(String sNombre) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no válido");
        }

        this.nombre = sNombre;
    }

    /**
     * Aumenta la velocidad del motor del kart.
     * @param iCantidad int cantidad que se quiere acelerar
     */
    public void acelerar(int iCantidad) {
        motor.acelerar(iCantidad);
    }

    /**
     * Reduce la velocidad del motor del kart.
     * @param iCantidad int cantidad que se quiere frenar
     */
    public void frenar(int iCantidad) {
        motor.frenar(iCantidad);
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Kart kart = (Kart) otro;
        return Objects.equals(identificador, kart.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Kart{" +
                "identificador='" + identificador + '\'' + ", nombre='" + nombre + '\'' + ", motor=" + motor + '}';
    }
}
