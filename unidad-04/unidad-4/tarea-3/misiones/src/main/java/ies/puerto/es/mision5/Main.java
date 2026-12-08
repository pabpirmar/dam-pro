package ies.puerto.es.mision5;

/**
 * Demostracion de la Mision 5.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        CronometroCarrera crono1 = new CronometroCarrera();
        CronometroCarrera crono2 = new CronometroCarrera("crono-1");
        CronometroCarrera crono3 = new CronometroCarrera("crono-1", 2, 65);

        crono2.registrarVuelta(72);
        crono2.registrarVuelta(68);
        crono2.registrarVuelta(70);
        System.out.println("Tras vueltas (72, 68, 70): " + crono2);

        System.out.println("crono1 es igual a crono2: " + crono1.equals(crono2));
        System.out.println("crono2 es igual a crono3: " + crono2.equals(crono3));
    }
}