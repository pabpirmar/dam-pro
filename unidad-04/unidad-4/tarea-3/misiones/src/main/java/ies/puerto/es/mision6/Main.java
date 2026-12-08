package ies.puerto.es.mision6;

/**
 * Demostracion de la Mision 6.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        Personaje p1 = new Personaje();
        Personaje p2 = new Personaje("pj-1");
        Personaje p3 = new Personaje("pj-1", "Guerrero", 80, 150);

        p2.recibirDanio(40);
        System.out.println("Tras dano 40: " + p2);
        System.out.println("Curar 50: " + p2.curar(50) + " -> " + p2);
        p2.recibirDanio(120);
        System.out.println("Tras dano mortal: " + p2);
        System.out.println("Curar con vida 0: " + p2.curar(20) + " -> " + p2);

        System.out.println("p1 es igual a p2: " + p1.equals(p2));
        System.out.println("p2 es igual a p3: " + p2.equals(p3));
    }
}