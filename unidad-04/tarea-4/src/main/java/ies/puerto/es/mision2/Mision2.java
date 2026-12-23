package ies.puerto.es.mision2;

/**
 * Prueba de Arma y Guerrero.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Mision2 {

    /**
     * Ejecuta las pruebas de Mision2.
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {
        Arma arma = new Arma("A1", 20, 2);
        Guerrero guerrero = new Guerrero("G1", "Arthur", arma);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Inicial: " + guerrero);
        System.out.println("Ataque 1: " + guerrero.atacar());
        System.out.println("Durabilidad restante: " + guerrero.getArma().getDurabilidad());

        System.out.println("\n=== CASO LÍMITE ===");
        System.out.println("Ataque 2: " + guerrero.atacar());
        System.out.println("Durabilidad restante: " + guerrero.getArma().getDurabilidad());
        System.out.println("Ataque 3 (arma rota): " + guerrero.atacar());
    }
}