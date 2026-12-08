package ies.puerto.es.mision8;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una sala multijugador con codigo de acceso.
 * @author pabpirmar
 * @version 1.0.0
 */
public class SalaMultijugador {

    private final String id;
    private final String codigo;
    private boolean ocupada;

    /**
     * Crea una sala libre con codigo ABC123.
     */
    public SalaMultijugador() {
        this(UUID.randomUUID().toString(), "ABC123", false);
    }

    /**
     * Crea una sala libre con id especifico y codigo ABC123.
     * @param id String del id de la sala
     */
    public SalaMultijugador(String id) {
        this(id, "ABC123", false);
    }

    /**
     * Crea una sala libre con id y codigo personalizados.
     * @param id String del id de la sala
     * @param codigo String del codigo de 6 caracteres A-Z o 0-9
     */
    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    /**
     * Crea una sala con todos sus datos.
     * @param id String del id de la sala
     * @param codigo String del codigo de 6 caracteres A-Z o 0-9
     * @param ocupada boolean del estado de ocupacion
     */
    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (!esCodigoValido(codigo)) {
            throw new IllegalArgumentException("El codigo debe tener 6 caracteres de A-Z o 0-9.");
        }
        this.id = id;
        this.codigo = codigo;
        this.ocupada = ocupada;
    }

    /**
     * Comprueba si un codigo tiene 6 caracteres validos (A-Z o 0-9).
     * @param codigo String del codigo a validar
     * @return boolean true si es valido, false en caso contrario
     */
    public static boolean esCodigoValido(String codigo) {
        if (codigo == null) {
            return false;
        }
        return codigo.matches("[A-Z0-9]{6}");
    }

    /**
     * Permite entrar a la sala si esta libre y el codigo coincide.
     * @param intento String del codigo introducido
     * @return boolean true si entra y ocupa la sala, false en caso contrario
     */
    public boolean entrar(String intento) {
        if (intento == null || intento.isBlank()) {
            throw new IllegalArgumentException("El intento no puede ser nulo ni estar en blanco.");
        }
        if (this.ocupada || !this.codigo.equals(intento)) {
            return false;
        }
        this.ocupada = true;
        return true;
    }

    /**
     * Devuelve el id de la sala.
     * @return String del id de la sala
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve el codigo de la sala.
     * @return String del codigo de la sala
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Indica si la sala esta ocupada.
     * @return boolean true si esta ocupada, false si esta libre
     */
    public boolean isOcupada() {
        return ocupada;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        SalaMultijugador that = (SalaMultijugador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SalaMultijugador{id='" + id + "', ocupada=" + ocupada + "}";
    }
}
