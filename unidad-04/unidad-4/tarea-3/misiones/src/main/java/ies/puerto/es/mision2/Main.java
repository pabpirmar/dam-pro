package ies.puerto.es.mision2;

/**
 * Demostracion de la Mision 2.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        Avatar avatar1 = new Avatar();
        Avatar avatar2 = new Avatar("av-1");
        Avatar avatar3 = new Avatar("av-1", "Heroe", 3, -1);

        avatar1.mover(3, -1);
        System.out.println("Avatar 1 movido: " + avatar1);
        System.out.println("Avatar 3 inicial: " + avatar3);
        System.out.println("Comparten casilla avatar1 y avatar3: " + avatar1.comparteCasillaCon(avatar3));

        System.out.println("avatar1 es igual a avatar2: " + avatar1.equals(avatar2));
        System.out.println("avatar2 es igual a avatar3: " + avatar2.equals(avatar3));
    }
}