
package ies.puerto.es.reto7;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa un inventario que almacena objetos.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Inventario {

    private final String identificador;
    private final List<Objeto> elementos;

    /**
     * Crea un inventario con identificador aleatorio.
     */
    public Inventario() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un inventario con identificador.
     *
     * @param identificador String identificador del inventario
     */
    public Inventario(String identificador) {
        this(identificador, new Objeto[0]);
    }

    /**
     * Crea un inventario con identificador y elementos iniciales.
     *
     * @param identificador String identificador del inventario
     * @param elementos Objeto[] elementos iniciales del inventario
     */
    public Inventario(String identificador, Objeto[] elementos) {
        this.identificador = identificador;
        this.elementos = new ArrayList<>();

        if (elementos != null) {
            for (Objeto objeto : elementos) {
                if (objeto != null) {
                    agregar(objeto);
                }
            }
        }
    }

    /**
     * Obtiene el identificador del inventario.
     *
     * @return String identificador del inventario
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene los elementos del inventario.
     *
     * @return Objeto[] copia de los elementos almacenados
     */
    public Objeto[] getElementos() {
        return elementos.toArray(new Objeto[0]);
    }

    /**
     * Agrega un objeto si no existe otro con el mismo identificador.
     *
     * @param objeto Objeto elemento que se desea agregar
     * @return boolean true si se ha agregado correctamente
     */
    public boolean agregar(Objeto objeto) {
        if (objeto == null || buscar(objeto.getIdentificador()) != null) {
            return false;
        }

        elementos.add(objeto);
        return true;
    }

    /**
     * Busca un objeto por su identificador.
     *
     * @param identificador String identificador que se desea buscar
     * @return Objeto objeto encontrado o null si no existe
     */
    public Objeto buscar(String identificador) {
        if (identificador == null) {
            return null;
        }

        for (Objeto objeto : elementos) {
            if (identificador.equals(objeto.getIdentificador())) {
                return objeto;
            }
        }

        return null;
    }

    /**
     * Elimina un objeto por su identificador.
     *
     * @param identificador String identificador del objeto que se elimina
     * @return boolean true si se ha eliminado correctamente
     */
    public boolean eliminar(String identificador) {
        Objeto objeto = buscar(identificador);

        if (objeto == null) {
            return false;
        }

        elementos.remove(objeto);
        return true;
    }

    /**
     * Cuenta los objetos almacenados.
     *
     * @return int cantidad de objetos del inventario
     */
    public int contar() {
        return elementos.size();
    }

    /**
     * Compara dos inventarios por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Inventario)) {
            return false;
        }

        Inventario inventario = (Inventario) otro;
        return Objects.equals(identificador, inventario.identificador);
    }

    /**
     * Calcula el código hash del inventario.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del inventario.
     *
     * @return String representación textual del inventario
     */
    public String toString() {
        return "Inventario{identificador='" + identificador + "', elementos=" + elementos + "}";
    }
}
