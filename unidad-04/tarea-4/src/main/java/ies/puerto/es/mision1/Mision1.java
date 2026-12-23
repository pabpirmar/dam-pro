package ies.puerto.es.mision1;

/**
 * Prueba de Motor y Kart.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Mision1 {

    /**
     * Ejecuta las pruebas de Mision1.
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {
        Motor motor = new Motor("M1", 80, 0);
        Kart kart = new Kart("K1", "Rayo", motor);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Inicial: " + kart);
        kart.acelerar(30);
        System.out.println("Acelerar 30: " + kart.getMotor().getVelocidad());
        kart.frenar(10);
        System.out.println("Frenar 10: " + kart.getMotor().getVelocidad());

        System.out.println("\n=== CASO LÍMITE ===");
        kart.acelerar(100);
        System.out.println("Acelerar 100: " + kart.getMotor().getVelocidad());
        kart.frenar(200);
        System.out.println("Frenar 200: " + kart.getMotor().getVelocidad());
    }
}