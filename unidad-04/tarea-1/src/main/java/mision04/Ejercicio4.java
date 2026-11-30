package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Monedero monedero = new Monedero("Shadow");
        System.out.println("Inicial: " + monedero.getMonedas());

        monedero.ganarMonedas(50);
        System.out.println("Tras ganar: " + monedero.getMonedas());

        monedero.gastarMonedas(80);
        System.out.println("Tras comprar: " + monedero.getMonedas());

        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);

        System.out.println("Final: " + monedero.getMonedas());

        try {
            Monedero monederoNulo = new Monedero(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        try {
            Monedero monederoVacio = new Monedero("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción esperada: " + e.getMessage());
        }

        System.out.println(monedero);

        Monedero clon = new Monedero("Shadow");
        Monedero otro = new Monedero("Ghost");

        System.out.println("Misma referencia: " + (monedero == clon));
        System.out.println("Misma identidad: " + monedero.equals(clon));
        System.out.println("Identidad diferente: " + monedero.equals(otro));
        System.out.println("Comparación con null: " + monedero.equals(null));
        System.out.println("Comparación con otro tipo: " + monedero.equals("Shadow"));
        System.out.println("Mismo hash: " + (monedero.hashCode() == clon.hashCode()));
    }
}
