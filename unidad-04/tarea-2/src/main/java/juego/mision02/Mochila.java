package juego.mision02;

/**
 * Clase que ordena los valores de un array dependiendo de su valor
 * @author pabpirmar
 * @version 1.0.0
 */
public final class Mochila {
    private Mochila() {
    }

    /**
     * Funcion que mueve las maldiciones al fondo de la mochila
     * @param mochila int de array de los valores de la mochila
     * @return int de la mochila ordenada
     * @throws IllegalArgumentException si el valor en invalido
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        if (mochila == null) {
            throw new IllegalArgumentException();
        }
        if (mochila.length == 0) {
            return new int[0];
        }
        int[] mochilaOrdenada = new int[mochila.length];
        int posicion = 0;
        for (int i = 0; i < mochila.length; i++) {
            int valor = mochila[i];
            if (valor >= 0) {
                mochilaOrdenada[posicion] = valor;
                posicion ++;
            }
        }

        for (int i = 0; i < mochila.length || posicion < mochila.length; i++) {
            int valor = mochila[i];
            if (valor < 0) {
                mochilaOrdenada[posicion] = valor;
                posicion ++;
            }
        }
        return mochilaOrdenada;
    }

}
