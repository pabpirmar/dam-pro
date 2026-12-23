
package ies.puerto.es.desafio8;

/**
 * Prueba las clases Equipo y Jugador.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Desafio8 {

    /**
     * Ejecuta las pruebas del Desafío 8.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Jugador jugador1 = new Jugador("J1", 100);
        Jugador jugador2 = new Jugador("J2", 150);
        Jugador jugador3 = new Jugador("J3", 75);

        Equipo equipo = new Equipo("E1");

        System.out.println("=== CASO CORRECTO ===");

        System.out.println("Agregar jugador 1: " + equipo.agregar(jugador1));
        System.out.println("Agregar jugador 2: " + equipo.agregar(jugador2));
        System.out.println("Agregar jugador 3: " + equipo.agregar(jugador3));

        System.out.println("Jugadores del equipo: " + equipo.contar());
        System.out.println("Puntos totales: " + equipo.totalPuntos());
        System.out.println("Mejor jugador: " + equipo.mejorJugador());

        System.out.println("\n=== CASOS LÍMITE ===");

        System.out.println("Agregar jugador duplicado: " + equipo.agregar(jugador1));
        System.out.println("Agregar jugador nulo: " + equipo.agregar(null));
        System.out.println("Buscar jugador inexistente: " + equipo.buscar("J99"));

        jugador3.sumar(100);
        System.out.println("Mejor jugador después de sumar puntos: "
                + equipo.mejorJugador());

        System.out.println("Eliminar jugador 2: " + equipo.eliminar("J2"));
        System.out.println("Eliminar jugador inexistente: " + equipo.eliminar("J99"));

        System.out.println("Jugadores restantes: " + equipo.contar());
        System.out.println("Puntos totales finales: " + equipo.totalPuntos());

        Equipo equipoVacio = new Equipo("E2");
        System.out.println("Mejor jugador de equipo vacío: "
                + equipoVacio.mejorJugador());

        System.out.println("\nEquipo final: " + equipo);
    }
}
