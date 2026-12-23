
package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa un robot que utiliza una batería para desplazarse.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Robot {

    private final String identificador;
    private String nombre;
    private int sector;
    private final Bateria bateria;

    /**
     * Crea un robot por defecto.
     */
    public Robot() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un robot con un identificador.
     *
     * @param identificador String identificador del robot
     */
    public Robot(String identificador) {
        this(identificador, "Robot", 0, new Bateria());
    }

    /**
     * Crea un robot con todos sus datos.
     *
     * @param identificador String identificador del robot
     * @param nombre String nombre del robot
     * @param iSector int sector inicial
     * @param bateria Bateria batería del robot
     */
    public Robot(String identificador, String nombre, int iSector, Bateria bateria) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.sector = iSector;
        this.bateria = bateria;
    }

    /**
     * Devuelve el identificador.
     *
     * @return String identificador del robot
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve el nombre.
     *
     * @return String nombre del robot
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el sector actual.
     *
     * @return int sector actual
     */
    public int getSector() {
        return sector;
    }

    /**
     * Devuelve la batería.
     *
     * @return Bateria batería del robot
     */
    public Bateria getBateria() {
        return bateria;
    }

    /**
     * Modifica el nombre del robot.
     *
     * @param nombre String nuevo nombre del robot
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Mueve el robot al siguiente sector si tiene energía.
     *
     * @return boolean true si el movimiento se realiza
     */
    public boolean mover() {
        if (!bateria.consumir(10)) {
            return false;
        }

        sector++;
        return true;
    }

    /**
     * Recarga la batería del robot.
     *
     * @param iCantidad int cantidad de energía que se recarga
     */
    public void recargar(int iCantidad) {
        bateria.recargar(iCantidad);
    }

    /**
     * Crea un robot con identificador, nombre y batería.
     *
     * @param identificador String identificador del robot
     * @param nombre String nombre del robot
     * @param bateria Bateria batería del robot
     */
    public Robot(String identificador, String nombre, Bateria bateria) {
        this(identificador, nombre, 0, bateria);
    }

    /**
     * Hace trabajar al robot consumiendo energía de su batería.
     *
     * @param iCantidad int cantidad de energía que consume
     * @return boolean true si pudo realizar el trabajo
     */
    public boolean trabajar(int iCantidad) {
        return bateria.consumir(iCantidad);
    }


    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Robot robot = (Robot) otro;
        return Objects.equals(identificador, robot.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", sector=" + sector +
                ", bateria=" + bateria +
                '}';
    }
}
