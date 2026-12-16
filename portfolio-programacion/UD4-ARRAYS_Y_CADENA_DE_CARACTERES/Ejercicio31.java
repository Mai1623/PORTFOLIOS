import java.util.Locale;
import java.util.Scanner;

/*
 * Analiza un correo con las comprobaciones pedidas en el enunciado:
 * recorta espacios exteriores, convierte a minúsculas, busca @ y un punto
 * posterior, y comprueba que no queden espacios interiores.
 */
public class Ejercicio31 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce una dirección de correo: ");
        String correo = teclado.nextLine().trim().toLowerCase(Locale.ROOT);
        teclado.close();

        int posicionArroba = correo.indexOf('@');
        boolean contieneArroba = posicionArroba >= 0;
        boolean puntoDespuesDeArroba = contieneArroba
                && correo.indexOf('.', posicionArroba + 1) >= 0;
        boolean noContieneEspacios = !correo.contains(" ");

        System.out.println("Correo en minúsculas y sin espacios exteriores: " + correo);
        System.out.println("Contiene @: " + contieneArroba);
        System.out.println("Tiene un punto después de @: " + puntoDespuesDeArroba);
        System.out.println("No contiene espacios interiores: " + noContieneEspacios);

        boolean correoValido = !correo.isEmpty() && contieneArroba
                && puntoDespuesDeArroba && noContieneEspacios;
        System.out.println("Resultado: " + (correoValido ? "comprobaciones superadas" : "revisar dirección"));
    }
}
