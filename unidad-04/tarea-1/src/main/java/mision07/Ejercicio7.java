package mision07;

/**
 * Programa de prueba de la misión 7.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio7 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Armadura armadura = new Armadura("Alpha", 80);
        System.out.println(armadura);

        System.out.println(armadura.recibirGolpe());
        System.out.println(armadura.recibirGolpe());

        System.out.println(armadura);

        Armadura clon = new Armadura("Alpha", 100);
        Armadura otra = new Armadura("Beta", 50);

        System.out.println("Misma referencia: " + (armadura == clon));
        System.out.println("Iguales: " + armadura.equals(clon));
        System.out.println("Distintos: " + armadura.equals(otra));
        System.out.println("Null: " + armadura.equals(null));
        System.out.println("Otra clase: " + armadura.equals("Alpha"));
        System.out.println("Mismo hash: " + (armadura.hashCode() == clon.hashCode()));

        try {
            Armadura resistenciaBaja = new Armadura("Gamma", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Armadura resistenciaAlta = new Armadura("Gamma", 101);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Armadura nombreVacio = new Armadura("   ", 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
