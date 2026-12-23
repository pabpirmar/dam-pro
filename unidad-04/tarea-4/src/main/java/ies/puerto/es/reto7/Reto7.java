
package ies.puerto.es.reto7;

/**
 * Prueba las clases Aventurero, Inventario y Objeto.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Reto7 {

    /**
     * Ejecuta las pruebas del Reto 7.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Objeto objeto1 = new Objeto("O1", "Espada");
        Objeto objeto2 = new Objeto("O2", "Escudo");
        Objeto objeto3 = new Objeto("O3", "Poción");

        Inventario inventario = new Inventario("I1");
        Aventurero aventurero = new Aventurero("A1", inventario);

        System.out.println("=== CASO CORRECTO ===");

        System.out.println("Aventurero inicial: " + aventurero);

        System.out.println("Recoger espada: " + aventurero.recoger(objeto1));
        System.out.println("Recoger escudo: " + aventurero.recoger(objeto2));
        System.out.println("Recoger poción: " + aventurero.recoger(objeto3));

        System.out.println("Objetos en inventario: " + inventario.contar());
        System.out.println("Buscar espada: " + inventario.buscar("O1"));

        System.out.println("\n=== CASOS LÍMITE ===");

        System.out.println("Recoger espada duplicada: " + aventurero.recoger(objeto1));
        System.out.println("Recoger objeto nulo: " + aventurero.recoger(null));
        System.out.println("Buscar objeto inexistente: " + inventario.buscar("O99"));

        System.out.println("Eliminar escudo: " + inventario.eliminar("O2"));
        System.out.println("Eliminar objeto inexistente: " + inventario.eliminar("O99"));

        System.out.println("Objetos restantes: " + inventario.contar());
        System.out.println("Estado final: " + aventurero);
    }
}
