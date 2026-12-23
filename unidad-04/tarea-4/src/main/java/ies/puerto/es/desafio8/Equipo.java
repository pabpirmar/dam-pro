
package ies.puerto.es.desafio8;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa un equipo formado por varios jugadores.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Equipo {

    private final String identificador;
    private final List<Jugador> elementos;

    /**
     * Crea un equipo con identificador aleatorio.
     */
    public Equipo() {
        this(UUID.randomUUID().toString());
    }

    /**
     * Crea un equipo con identificador.
     *
     * @param identificador String identificador del equipo
     */
    public Equipo(String identificador) {
        this(identificador, new Jugador[0]);
    }

    /**
     * Crea un equipo con identificador y jugadores iniciales.
     *
     * @param identificador String identificador del equipo
     * @param elementos Jugador[] jugadores iniciales del equipo
     */
    public Equipo(String identificador, Jugador[] elementos) {
        this.identificador = identificador;
        this.elementos = new ArrayList<>();

        if (elementos != null) {
            for (Jugador jugador : elementos) {
                if (jugador != null) {
                    agregar(jugador);
                }
            }
        }
    }

    /**
     * Obtiene el identificador del equipo.
     *
     * @return String identificador del equipo
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene los jugadores del equipo.
     *
     * @return Jugador[] copia de los jugadores del equipo
     */
    public Jugador[] getElementos() {
        return elementos.toArray(new Jugador[0]);
    }

    /**
     * Agrega un jugador si no existe otro con el mismo identificador.
     *
     * @param objeto Jugador que se desea agregar
     * @return boolean true si se ha agregado correctamente
     */
    public boolean agregar(Jugador objeto) {
        if (objeto == null || buscar(objeto.getIdentificador()) != null) {
            return false;
        }

        elementos.add(objeto);
        return true;
    }

    /**
     * Busca un jugador por su identificador.
     *
     * @param identificador String identificador del jugador
     * @return Jugador jugador encontrado o null si no existe
     */
    public Jugador buscar(String identificador) {
        if (identificador == null) {
            return null;
        }

        for (Jugador jugador : elementos) {
            if (identificador.equals(jugador.getIdentificador())) {
                return jugador;
            }
        }

        return null;
    }

    /**
     * Elimina un jugador por su identificador.
     *
     * @param identificador String identificador del jugador
     * @return boolean true si se ha eliminado correctamente
     */
    public boolean eliminar(String identificador) {
        Jugador jugador = buscar(identificador);

        if (jugador == null) {
            return false;
        }

        elementos.remove(jugador);
        return true;
    }

    /**
     * Cuenta los jugadores del equipo.
     *
     * @return int cantidad de jugadores
     */
    public int contar() {
        return elementos.size();
    }

    /**
     * Calcula la suma de puntos de todos los jugadores.
     *
     * @return long puntuación total del equipo
     */
    public long totalPuntos() {
        long lTotal = 0;

        for (Jugador jugador : elementos) {
            lTotal += jugador.getPuntos();
        }

        return lTotal;
    }

    /**
     * Obtiene el jugador con mayor puntuación.
     *
     * @return Jugador jugador con más puntos o null si el equipo está vacío
     */
    public Jugador mejorJugador() {
        if (elementos.isEmpty()) {
            return null;
        }

        Jugador mejor = elementos.get(0);

        for (Jugador jugador : elementos) {
            if (jugador.getPuntos() > mejor.getPuntos()) {
                mejor = jugador;
            }
        }

        return mejor;
    }

    /**
     * Compara dos equipos por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }

        if (!(otro instanceof Equipo)) {
            return false;
        }

        Equipo equipo = (Equipo) otro;
        return Objects.equals(identificador, equipo.identificador);
    }

    /**
     * Calcula el código hash del equipo.
     *
     * @return int código hash del identificador
     */
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información del equipo.
     *
     * @return String representación textual del equipo
     */
    public String toString() {
        return "Equipo{identificador='" + identificador + "', elementos=" + elementos + "}";
    }
}
