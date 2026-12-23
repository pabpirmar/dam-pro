
package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Representa una nave espacial.
 *
 * @author pabpirmar
 * @version 1.0.0
 */
public class Nave {

    private static final int COMBUSTIBLE_DESPEGUE = 10;

    private final String identificador;
    private final Motor motor;
    private final Deposito deposito;

    /**
     * Crea una nave con identificador aleatorio,
     * motor apagado y depósito predeterminado.
     */
    public Nave() {
        this(UUID.randomUUID().toString(), new Motor(), new Deposito());
    }

    /**
     * Crea una nave con identificador y componentes predeterminados.
     *
     * @param identificador String identificador de la nave
     */
    public Nave(String identificador) {
        this(identificador, new Motor(), new Deposito());
    }

    /**
     * Crea una nave con motor y depósito.
     *
     * @param identificador String identificador de la nave
     * @param motor Motor motor de la nave
     * @param deposito Deposito depósito de combustible
     */
    public Nave(String identificador, Motor motor, Deposito deposito) {
        this.identificador = identificador;
        this.motor = motor;
        this.deposito = deposito;
    }

    /**
     * Obtiene el identificador de la nave.
     *
     * @return String identificador de la nave
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene el motor de la nave.
     *
     * @return Motor motor de la nave
     */
    public Motor getMotor() {
        return motor;
    }

    /**
     * Obtiene el depósito de la nave.
     *
     * @return Deposito depósito de la nave
     */
    public Deposito getDeposito() {
        return deposito;
    }

    /**
     * Intenta despegar consumiendo combustible y encendiendo el motor.
     *
     * @return boolean true si el despegue se realiza correctamente
     */
    public boolean despegar() {
        if (motor == null || deposito == null || motor.getEncendido()) {
            return false;
        }

        if (!deposito.consumir(COMBUSTIBLE_DESPEGUE)) {
            return false;
        }

        motor.encender();
        return true;
    }

    /**
     * Aterriza la nave apagando el motor.
     */
    public void aterrizar() {
        if (motor != null) {
            motor.apagar();
        }
    }

    /**
     * Intenta repostar la nave.
     *
     * @param cantidad int cantidad de combustible que se añade
     * @return boolean true si se ha añadido combustible
     */
    public boolean repostar(int cantidad) {
        if (deposito == null || cantidad <= 0) {
            return false;
        }

        int iCombustibleAnterior = deposito.getCombustible();
        deposito.recargar(cantidad);

        return deposito.getCombustible() > iCombustibleAnterior;
    }

    /**
     * Compara dos naves por su identificador.
     *
     * @param otro Object objeto con el que comparar
     * @return boolean true si tienen el mismo identificador
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Nave)) {
            return false;
        }

        Nave naveOtra = (Nave) otro;
        return Objects.equals(identificador, naveOtra.identificador);
    }

    /**
     * Calcula el código hash de la nave.
     *
     * @return int código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(identificador);
    }

    /**
     * Devuelve la información de la nave.
     *
     * @return String representación de la nave
     */
    @Override
    public String toString() {
        return "Nave{" + "identificador='" + identificador + '\'' + ", motor=" + motor + ", deposito=" + deposito + '}';
    }
}
