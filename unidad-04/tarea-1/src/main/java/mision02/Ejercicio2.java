package mision02;

/**
 * Prueba de la misión 2.
 * @author pabpirmar
 * @version 1.0.1
 */
public class Ejercicio2 {
    /**
     * Método principal.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Espada espadaBasica = new Espada("Espada básica", "Madera", 10);
        Espada espadaGuerrera = new Espada("Espada guerrera", "Hierro", 25);
        Espada espadaLegendaria = new Espada("Espada legendaria", "Diamante", 50);

        espadaBasica.mostrarInformacion();
        espadaGuerrera.mostrarInformacion();
        espadaLegendaria.mostrarInformacion();

        try {
            new Espada("", "Madera", 10);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Excepción esperada: " + excepcion.getMessage());
        }

        try {
            new Espada("Rota", null, 10);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Excepción esperada: " + excepcion.getMessage());
        }

        try {
            new Espada("Goma", "Goma", 0);
        } catch (IllegalArgumentException excepcion) {
            System.out.println("Excepción esperada: " + excepcion.getMessage());
        }

        System.out.println(espadaBasica);

        Espada espadaBasicaCopia = new Espada("Espada básica", "Acero", 99);
        System.out.println("Misma referencia: " + (espadaBasica == espadaBasicaCopia));
        System.out.println("Misma identidad: " + espadaBasica.equals(espadaBasicaCopia));
        System.out.println("Identidad diferente: " + espadaBasica.equals(espadaGuerrera));
        System.out.println("Comparación con null: " + espadaBasica.equals(null));
        System.out.println("Comparación con otro tipo: " + espadaBasica.equals("Espada básica"));
        System.out.println("Mismo hash: " + (espadaBasica.hashCode() == espadaBasicaCopia.hashCode()));
    }
}

