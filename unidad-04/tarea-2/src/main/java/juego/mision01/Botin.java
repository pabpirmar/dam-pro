package juego.mision01;

/**
 * Clase que suma el valor de las piezas que superen el umbral
 * @author pabpirmar
 * @version 1.0.0
 */
public final class Botin {
    /**
     * Constructor por defecto de la clase
     */
    private Botin() {
    }

    /**
     * Funcion que realiza la suma del botin de elite
     * @param valoresBotin int array de los valores del botin
     * @param umbralRareza int umbral de rareza
     * @return long con la suma de los valores
     * @throws IllegalArgumentException si el valor es invalido
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if(valoresBotin == null) {
            throw new IllegalArgumentException();
        }
        if (valoresBotin.length == 0){
            return 0L;
        }
        long suma = 0L;
        for (int valores:valoresBotin) {
            if (valores > umbralRareza){
                suma = suma + valores;
            }
        }
        return suma;
    }
}
