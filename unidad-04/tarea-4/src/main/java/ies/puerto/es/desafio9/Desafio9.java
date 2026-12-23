
package ies.puerto.es.desafio9;

/**
 * Prueba las clases Marcador, Partida y Torneo.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Desafio9 {

    /**
     * Ejecuta las pruebas del Desafío 9.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Marcador marcador1 = new Marcador("M1", 100);
        Marcador marcador2 = new Marcador("M2", 150);
        Marcador marcador3 = new Marcador("M3", 75);

        Partida partida1 = new Partida("P1", marcador1);
        Partida partida2 = new Partida("P2", marcador2);
        Partida partida3 = new Partida("P3", marcador3);

        Torneo torneo = new Torneo("T1");

        System.out.println("=== CASO CORRECTO ===");

        System.out.println("Agregar partida 1: " + torneo.agregar(partida1));
        System.out.println("Agregar partida 2: " + torneo.agregar(partida2));
        System.out.println("Agregar partida 3: " + torneo.agregar(partida3));

        System.out.println("Partidas del torneo: " + torneo.contar());
        System.out.println("Puntos totales: " + torneo.totalPuntos());
        System.out.println("Puntuación máxima: " + torneo.maximo());
        System.out.println("Media de puntos: " + torneo.media());

        System.out.println("Formato de 150 puntos: "
                + Marcador.formatear(150));
        System.out.println("Formato de 1 punto: "
                + Marcador.formatear(1));

        System.out.println("\n=== CASOS LÍMITE ===");

        System.out.println("Agregar partida duplicada: " + torneo.agregar(partida1));
        System.out.println("Agregar partida nula: " + torneo.agregar(null));
        System.out.println("Buscar partida inexistente: " + torneo.buscar("P99"));

        partida3.sumar(100);
        System.out.println("Puntos de la tercera partida tras sumar 100: "
                + partida3.getMarcador().getPuntos());

        System.out.println("Nuevo máximo: " + torneo.maximo());
        System.out.println("Nueva media: " + torneo.media());

        System.out.println("Eliminar partida 2: " + torneo.eliminar("P2"));
        System.out.println("Eliminar partida inexistente: " + torneo.eliminar("P99"));

        System.out.println("Partidas restantes: " + torneo.contar());
        System.out.println("Puntos totales finales: " + torneo.totalPuntos());

        Torneo torneoVacio = new Torneo("T2");
        System.out.println("Máximo de torneo vacío: " + torneoVacio.maximo());
        System.out.println("Media de torneo vacío: " + torneoVacio.media());

        System.out.println("\nTorneo final: " + torneo);
    }
}
