
package ies.puerto.es.desafio10;

/**
 * Prueba las clases Deposito, Motor, Nave y EstacionEspacial.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Desafio10 {

    /**
     * Ejecuta las pruebas del Desafío 10.
     *
     * @param args String[] argumentos de consola
     */
    public static void main(String[] args) {

        Deposito deposito1 = new Deposito("D1", 100, 50);
        Motor motor1 = new Motor("M1", false);
        Nave nave1 = new Nave("N1", motor1, deposito1);

        EstacionEspacial estacion = new EstacionEspacial("E1");

        System.out.println("=== CASO CORRECTO ===");

        System.out.println("Agregar nave: " + estacion.agregar(nave1));
        System.out.println("Naves en la estación: " + estacion.contar());

        System.out.println("Combustible inicial: "
                + nave1.getDeposito().getCombustible());

        System.out.println("Autorizar despegue: "
                + estacion.autorizarDespegue("N1"));

        System.out.println("Motor encendido: "
                + nave1.getMotor().getEncendido());

        System.out.println("Combustible después del despegue: "
                + nave1.getDeposito().getCombustible());

        nave1.aterrizar();

        System.out.println("Motor después de aterrizar: "
                + nave1.getMotor().getEncendido());

        System.out.println("Repostar 30 unidades: "
                + estacion.repostar("N1", 30));

        System.out.println("Combustible después de repostar: "
                + nave1.getDeposito().getCombustible());

        System.out.println("\n=== CASOS LÍMITE ===");

        System.out.println("Agregar nave duplicada: "
                + estacion.agregar(nave1));

        System.out.println("Agregar nave nula: "
                + estacion.agregar(null));

        System.out.println("Buscar nave inexistente: "
                + estacion.buscar("N99"));

        System.out.println("Autorizar despegue de nave inexistente: "
                + estacion.autorizarDespegue("N99"));

        System.out.println("Repostar nave inexistente: "
                + estacion.repostar("N99", 20));

        System.out.println("Intentar repostar cantidad negativa: "
                + estacion.repostar("N1", -10));

        nave1.getDeposito().consumir(70);

        System.out.println("Combustible restante: "
                + nave1.getDeposito().getCombustible());

        System.out.println("Intentar despegar sin combustible suficiente: "
                + estacion.autorizarDespegue("N1"));

        System.out.println("Motor encendido después del intento: "
                + nave1.getMotor().getEncendido());

        System.out.println("Eliminar nave: "
                + estacion.eliminar("N1"));

        System.out.println("Eliminar nave inexistente: "
                + estacion.eliminar("N99"));

        System.out.println("Naves restantes: " + estacion.contar());

        System.out.println("\nEstación final: " + estacion);
    }
}
