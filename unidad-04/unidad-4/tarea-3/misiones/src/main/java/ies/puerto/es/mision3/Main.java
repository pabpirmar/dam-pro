package ies.puerto.es.mision3;

/**
 * Demostracion de la Mision 3.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        PuertaSecreta puerta1 = new PuertaSecreta();
        PuertaSecreta puerta2 = new PuertaSecreta("puerta-1");
        PuertaSecreta puerta3 = new PuertaSecreta("puerta-1", "1234", true);

        System.out.println("Intento fallido: " + puerta2.intentarAbrir("9999") + " -> " + puerta2);
        System.out.println("Intento correcto: " + puerta2.intentarAbrir("0000") + " -> " + puerta2);
        puerta2.cerrar();
        System.out.println("Tras cerrar: " + puerta2);

        System.out.println("puerta1 es igual a puerta2: " + puerta1.equals(puerta2));
        System.out.println("puerta2 es igual a puerta3: " + puerta2.equals(puerta3));
    }
}