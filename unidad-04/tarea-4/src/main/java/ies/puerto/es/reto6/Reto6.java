
package ies.puerto.es.reto6;

/**
 * Prueba las clases Arma, Escudo y Nave.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Reto6 {

    /**
     * Ejecuta las pruebas del Reto 6.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Arma arma = new Arma("A1", 20, 3);
        Escudo escudo = new Escudo("E1", 50);
        Nave nave = new Nave("N1", 100, arma, escudo);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Estado inicial: " + nave);

        int iDanio = nave.disparar();
        System.out.println("Daño del disparo: " + iDanio);
        System.out.println("Munición restante: " + nave.getArma().getMunicion());

        nave.recibirImpacto(30);
        System.out.println("Tras recibir impacto de 30: " + nave);

        System.out.println("\n=== CASO LÍMITE ===");

        nave.recibirImpacto(40);
        System.out.println("Tras recibir impacto de 40: " + nave);

        nave.recibirImpacto(200);
        System.out.println("Tras recibir impacto de 200: " + nave);

        int iUltimoDisparo = nave.disparar();
        System.out.println("Daño del disparo: " + iUltimoDisparo);

        nave.disparar();
        nave.disparar();

        System.out.println("Disparo sin munición: " + nave.disparar());
        System.out.println("Estado final: " + nave);
    }
}
