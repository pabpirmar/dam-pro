package mision08;

/**
 * Programa de prueba de la misión 8.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Cofre cofre = new Cofre("Alpha", 50);
        System.out.println(cofre);

        System.out.println(cofre.abrir());
        System.out.println(cofre.abrir());

        System.out.println(cofre);

        Cofre clon = new Cofre("Alpha", 100);
        Cofre otro = new Cofre("Beta", 25);

        System.out.println("Misma referencia: " + (cofre == clon));
        System.out.println("Iguales: " + cofre.equals(clon));
        System.out.println("Distintos: " + cofre.equals(otro));
        System.out.println("Null: " + cofre.equals(null));
        System.out.println("Otra clase: " + cofre.equals("Alpha"));
        System.out.println("Mismo hash: " + (cofre.hashCode() == clon.hashCode()));

        try {
            Cofre monedasCero = new Cofre("Gamma", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Cofre nombreVacio = new Cofre("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
