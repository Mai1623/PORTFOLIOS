/** Muestra el desbordamiento de un byte. */
public class Rango {
    public static void main(String[] args) {
        byte maximo = Byte.MAX_VALUE;
        byte siguiente = (byte) (maximo + 1);
        System.out.println("Valor máximo de byte: " + maximo);
        System.out.println("Siguiente valor: " + siguiente);
    }
}
