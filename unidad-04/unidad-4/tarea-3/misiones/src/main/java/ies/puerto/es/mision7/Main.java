package ies.puerto.es.mision7;

/**
 * Demostracion de la Mision 7.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        Monedero m1 = new Monedero();
        Monedero m2 = new Monedero("mon-1");
        Monedero m3 = new Monedero("mon-1", 100);

        m2.anadir(30);
        System.out.println("Gastar 25: " + m2.gastar(25) + " -> " + m2);
        System.out.println("Gastar 6: " + m2.gastar(6) + " -> " + m2);
        System.out.println("Gastar 5: " + m2.gastar(5) + " -> " + m2);

        System.out.println("m1 es igual a m2: " + m1.equals(m2));
        System.out.println("m2 es igual a m3: " + m2.equals(m3));
    }
}
