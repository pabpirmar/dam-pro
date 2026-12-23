
package ies.puerto.es.mision4;

/**
 * Prueba las clases Cerradura y Cofre.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Mision4 {

    /**
     * Ejecuta las pruebas de Mision4.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Cerradura cerradura = new Cerradura("C1", "1234", false);
        Cofre cofre = new Cofre("C1", cerradura, 100);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Estado inicial: " + cofre);

        boolean bAbierto = cofre.abrir("1234");
        System.out.println("¿Se ha abierto el cofre?: " + bAbierto);

        int iTesoro = cofre.recoger();
        System.out.println("Tesoro recogido: " + iTesoro);
        System.out.println("Estado final: " + cofre);

        System.out.println("\n=== CASO LÍMITE ===");

        boolean bIntento = cofre.abrir("0000");
        System.out.println("¿Se ha abierto con código incorrecto?: " + bIntento);

        int iTesoroRestante = cofre.recoger();
        System.out.println("Tesoro recogido con el cofre cerrado: " + iTesoroRestante);

        System.out.println("Estado final: " + cofre);
    }
}
