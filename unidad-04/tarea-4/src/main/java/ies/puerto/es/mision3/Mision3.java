
package ies.puerto.es.mision3;

/**
 * Prueba de Bateria y Robot.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Mision3 {

    /**
     * Ejecuta las pruebas de Mision3.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {
        Bateria bateria = new Bateria("B1", 100, 80);
        Robot robot = new Robot("R1", "Wall-E", bateria);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Inicial: " + robot);
        robot.trabajar(30);
        System.out.println("Tras trabajar 30: " + robot.getBateria().getEnergia());
        robot.recargar(20);
        System.out.println("Tras recargar 20: " + robot.getBateria().getEnergia());

        System.out.println("\n=== CASO LÍMITE ===");
        robot.recargar(200);
        System.out.println("Tras intentar recargar 200 (límite 100): "
                + robot.getBateria().getEnergia());
        robot.trabajar(200);
        System.out.println("Tras intentar trabajar 200 (límite 0): "
                + robot.getBateria().getEnergia());
    }
}
