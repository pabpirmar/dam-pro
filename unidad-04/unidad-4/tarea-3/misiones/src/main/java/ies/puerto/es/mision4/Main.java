package ies.puerto.es.mision4;

/**
 * Demostracion de la Mision 4.
 * @author pabpirmar
 * @version 1.0.0
 */
public class Main {

    /**
     * Metodo principal de prueba.
     * @param args String[] de los argumentos del programa
     */
    public static void main(String[] args) {
        RobotExplorador robot1 = new RobotExplorador();
        RobotExplorador robot2 = new RobotExplorador("rob-1");
        RobotExplorador robot3 = new RobotExplorador("rob-1", 5, 20);

        System.out.println("Consumir 7: " + robot2.consumir(7) + " -> " + robot2);
        System.out.println("Consumir 4: " + robot2.consumir(4) + " -> " + robot2);
        robot2.recargar(9);
        System.out.println("Tras recargar 9: " + robot2);

        System.out.println("robot1 es igual a robot2: " + robot1.equals(robot2));
        System.out.println("robot2 es igual a robot3: " + robot2.equals(robot3));
    }
}