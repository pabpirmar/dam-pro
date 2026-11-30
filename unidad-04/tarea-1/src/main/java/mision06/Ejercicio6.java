package mision06;

/**
 * Programa de prueba de la misión 6.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Pocion pocion = new Pocion("Alpha", 3);
        System.out.println(pocion);

        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());

        System.out.println(pocion);

        Pocion clon = new Pocion("Alpha", 5);
        Pocion otra = new Pocion("Beta", 2);

        System.out.println("Misma referencia: " + (pocion == clon));
        System.out.println("Iguales: " + pocion.equals(clon));
        System.out.println("Distintos: " + pocion.equals(otra));
        System.out.println("Null: " + pocion.equals(null));
        System.out.println("Otra clase: " + pocion.equals("Alpha"));
        System.out.println("Mismo hash: " + (pocion.hashCode() == clon.hashCode()));

        try {
            Pocion dosisCero = new Pocion("Gamma", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Pocion dosisSeis = new Pocion("Gamma", 6);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Pocion nombreVacio = new Pocion("   ", 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
