package ies.puerto.es.mision1;

/**
 * Demostracion de la Mision 1.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        Kart kart1 = new Kart();
        Kart kart2 = new Kart("kart-01");
        Kart kart3 = new Kart("kart-01", "Kart Turbo", 20, 120);

        System.out.println("Inicial: " + kart2);
        kart2.acelerar(30);
        System.out.println("Tras acelerar 30: " + kart2);
        kart2.acelerar(90);
        System.out.println("Tras acelerar 90 (tope 80): " + kart2);

        System.out.println("kart1 es igual a kart2: " + kart1.equals(kart2));
        System.out.println("kart2 es igual a kart3: " + kart2.equals(kart3));
    }
}