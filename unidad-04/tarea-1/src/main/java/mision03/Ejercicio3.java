package mision03;

/**
 * Programa de prueba de la misión 3.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Jugador jugador = new Jugador("Shadow");
        jugador.mostrarVida();

        jugador.recibirDanio(30);
        jugador.mostrarVida();

        jugador.recibirDanio(20);
        jugador.mostrarVida();

        jugador.curar(25);
        jugador.mostrarVida();

        try {
            Jugador jugadorNulo = new Jugador(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        try {
            Jugador jugadorVacio = new Jugador("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        System.out.println(jugador);

        Jugador clon = new Jugador("Shadow");
        Jugador otro = new Jugador("Ghost");

        System.out.println("Misma referencia: " + (jugador == clon));
        System.out.println("Misma identidad: " + jugador.equals(clon));
        System.out.println("Identidad diferente: " + jugador.equals(otro));
        System.out.println("Comparación con null: " + jugador.equals(null));
        System.out.println("Comparación con otro tipo: " + jugador.equals("Shadow"));
        System.out.println("Mismo hash: " + (jugador.hashCode() == clon.hashCode()));
    }
}
