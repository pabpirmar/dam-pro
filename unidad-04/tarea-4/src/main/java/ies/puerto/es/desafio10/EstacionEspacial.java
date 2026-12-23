
package ies.puerto.es.desafio10;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa una estación espacial que administra varias naves.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class EstacionEspacial {

    private final String identificador;
    private final List<Nave> elementos;

    /**
     * Crea una estación espacial con identificador aleatorio.
     */
    public EstacionEspacial() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea una estación espacial vacía.
     *
     * @param identificador String identificador de la estación
     */
    public EstacionEspacial(String identificador) {
        this.identificador = identificador;
        this.elementos = new ArrayList<>();
    }

    /**
     * Crea una estación espacial con una colección inicial de naves.
     *
     * @param identificador String identificador de la estación
     * @param elementos Nave[] naves iniciales
     */
    public EstacionEspacial(String identificador, Nave[] elementos) {
        this(identificador);

        if (elementos != null) {
            for (Nave nave : elementos) {
                agregar(nave);
            }
        }
    }

    /**
     * Obtiene el identificador de la estación.
     *
     * @return String identificador de la estación
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene las naves de la estación en un array.
     *
     * @return Nave[] copia de las naves almacenadas
     */
    public Nave[] getElementos() {
        return elementos.toArray(new Nave[0]);
    }

    /**
     * Agrega una nave si no existe otra con el mismo identificador.
     *
     * @param objeto Nave nave que se desea agregar
     * @return boolean true si se ha agregado correctamente
     */
    public boolean agregar(Nave objeto) {
        if (objeto == null || buscar(objeto.getIdentificador()) != null) {
            return false;
        }

        elementos.add(objeto);
        return true;
    }

    /**
     * Busca una nave por su identificador.
     *
     * @param identificador String identificador de la nave
     * @return Nave nave encontrada o null si no existe
     */
    public Nave buscar(String identificador) {
        for (Nave nave : elementos) {
            if (Objects.equals(nave.getIdentificador(), identificador)) {
                return nave;
            }
        }

        return null;
    }

    /**
     * Elimina una nave por su identificador.
     *
     * @param identificador String identificador de la nave
     * @return boolean true si se ha eliminado
     */
    public boolean eliminar(String identificador) {
        Nave nave = buscar(identificador);

        if (nave == null) {
            return false;
        }

        elementos.remove(nave);
        return true;
    }

    /**
     * Cuenta las naves almacenadas.
     *
     * @return int número de naves
     */
    public int contar() {
        return elementos.size();
    }

    /**
     * Busca una nave y autoriza su despegue.
     *
     * @param identificador String identificador de la nave
     * @return boolean true si el despegue se ha realizado
     */
    public boolean autorizarDespegue(String identificador) {
        Nave nave = buscar(identificador);

        if (nave == null) {
            return false;
        }

        return nave.despegar();
    }

    /**
     * Busca una nave y solicita que sea repostada.
     *
     * @param identificador String identificador de la nave
     * @param cantidad int cantidad de combustible que se añade
     * @return boolean true si se ha repostado correctamente
     */
    public boolean repostar(String identificador, int cantidad) {
        Nave nave = buscar(identificador);

        if (nave == null) {
            return false;
        }

        return nave.repostar(cantidad);
    }

    /**
     * Compara dos estaciones por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof EstacionEspacial)) {
            return false;
        }

        EstacionEspacial estacionOtra = (EstacionEspacial) otro;
        return Objects.equals(identificador, estacionOtra.identificador);
    }

    /**
     * Calcula el código hash de la estación.
     *
     * @return int código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información de la estación.
     *
     * @return String representación de la estación
     */
    @Override
    public String toString() {
        return "EstacionEspacial{" + "identificador='" + identificador + '\'' + ", elementos=" + elementos + '}';
    }
}
