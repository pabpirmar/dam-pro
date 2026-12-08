package ies.puerto.es.mision8;

/**
 * Demostracion de la Mision 8.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        SalaMultijugador sala1 = new SalaMultijugador();
        SalaMultijugador sala2 = new SalaMultijugador("sala-1");
        SalaMultijugador sala3 = new SalaMultijugador("sala-1", "XYZ987", true);

        System.out.println("Codigo null valido: " + SalaMultijugador.esCodigoValido(null));
        System.out.println("Entrar con codigo mal: " + sala2.entrar("000000") + " -> " + sala2);
        System.out.println("Entrar con codigo bien: " + sala2.entrar("ABC123") + " -> " + sala2);
        System.out.println("Entrar cuando ya esta ocupada: " + sala2.entrar("ABC123") + " -> " + sala2);

        System.out.println("sala1 es igual a sala2: " + sala1.equals(sala2));
        System.out.println("sala2 es igual a sala3: " + sala2.equals(sala3));
    }
}
