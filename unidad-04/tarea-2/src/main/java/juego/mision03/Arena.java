package juego.mision03;

/**
 * Clase que ceunta los rivales segun el rango
 * @author pabpirmar
 * @version 1.0.0
 */
public final class Arena {
    private Arena() {
    }

    /**
     * Funcion que cuenta los rivales
     * @param niveles String de los niveles
     * @param nivelMinimo int del nivel minimo
     * @param nivelMaximo int del nivel maximo
     * @return int de los rivales
     */
    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        if (niveles == null || niveles.isBlank()) {
            throw new IllegalArgumentException();
        }
        int rivales = 0;
        niveles = niveles.replace(" ", "");
        String [] arrayNiveles = niveles.split(",");
        for (int i = 0; i < arrayNiveles.length; i++) {
            if (arrayNiveles[i] == null || arrayNiveles[i].isBlank()) {
                throw new IllegalArgumentException();
            }
            int valor = Integer.parseInt(arrayNiveles[i]);
            if (valor > nivelMinimo && valor <= nivelMaximo) {
                rivales++;
            }
        }
        return rivales;
    }
}