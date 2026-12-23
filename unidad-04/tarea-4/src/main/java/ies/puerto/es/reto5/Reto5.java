
package ies.puerto.es.reto5;

/**
 * Prueba las clases Jugador, Monedero y Producto.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Reto5 {

    /**
     * Ejecuta las pruebas del Reto 5.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Monedero monedero = new Monedero("M1", 100);
        Jugador jugador = new Jugador("J1", "Mario", monedero);

        Producto producto1 = new Producto("P1", "Espada", 30);
        Producto producto2 = new Producto("P2", "Escudo", 90);

        System.out.println("=== CASO CORRECTO ===");
        System.out.println("Jugador inicial: " + jugador);
        System.out.println("Saldo inicial: " + monedero.getSaldo());

        boolean bCompra = jugador.comprar(producto1);
        System.out.println("¿Compra de espada realizada?: " + bCompra);
        System.out.println("Saldo después de comprar: " + monedero.getSaldo());

        System.out.println("\n=== CASOS LÍMITE ===");

        boolean bCompraInsuficiente = jugador.comprar(producto2);
        System.out.println("¿Compra de escudo realizada?: " + bCompraInsuficiente);
        System.out.println("Saldo después del intento: " + monedero.getSaldo());

        boolean bCompraNula = jugador.comprar(null);
        System.out.println("¿Compra de producto nulo realizada?: " + bCompraNula);

        boolean bGastoNegativo = monedero.gastar(-20);
        System.out.println("¿Se permite gastar una cantidad negativa?: " + bGastoNegativo);

        System.out.println("\nJugador final: " + jugador);
    }
}
