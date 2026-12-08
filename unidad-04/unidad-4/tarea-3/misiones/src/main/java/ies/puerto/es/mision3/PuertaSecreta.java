package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una puerta secreta con codigo de cuatro digitos.
 * @author pabpirmar
 * @version 1.0.0
 */
public class PuertaSecreta {

    private final String id;
    private final String codigo;
    private boolean abierta;

    /**
     * Crea una puerta secreta cerrada con codigo 0000.
     */
    public PuertaSecreta() {
        this(UUID.randomUUID().toString(), "0000", false);
    }

    /**
     * Crea una puerta secreta cerrada con id especifico y codigo 0000.
     *
     * @param id String del id de la puerta
     */
    public PuertaSecreta(String id) {
        this(id, "0000", false);
    }

    /**
     * Crea una puerta secreta cerrada con id y codigo personalizados.
     *
     * @param id     String del id de la puerta
     * @param codigo String del codigo de 4 digitos
     */
    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    /**
     * Crea una puerta secreta con todos sus datos.
     *
     * @param id      String del id de la puerta
     * @param codigo  String del codigo de 4 digitos
     * @param abierta boolean del estado inicial de apertura
     */
    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco.");
        }
        if (codigo == null || !codigo.matches("\\d{4}")) {
            throw new IllegalArgumentException("El codigo debe tener 4 digitos.");
        }
        this.id = id;
        this.codigo = codigo;
        this.abierta = abierta;
    }

    /**
     * Intenta abrir la puerta comprobando el codigo.
     *
     * @param intento String del codigo introducido
     * @return boolean true si abre la puerta, false si falla
     */
    public boolean intentarAbrir(String intento) {
        if (intento == null || intento.isBlank()) {
            throw new IllegalArgumentException("El intento no puede ser nulo ni estar en blanco.");
        }
        if (this.codigo.equals(intento)) {
            this.abierta = true;
            return true;
        }
        return false;
    }

    /**
     * Cierra la puerta secreta.
     */
    public void cerrar() {
        this.abierta = false;
    }

    /**
     * Devuelve el id de la puerta.
     *
     * @return String del id de la puerta
     */
    public String getId() {
        return id;
    }

    /**
     * Indica si la puerta esta abierta.
     *
     * @return boolean true si esta abierta, false si esta cerrada
     */
    public boolean isAbierta() {
        return abierta;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        PuertaSecreta that = (PuertaSecreta) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "PuertaSecreta{id='" + id + "', abierta=" + abierta + "}";
    }
}