import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Valida códigos de producto AA9999 usando Pattern y Matcher. */
public class Ejercicio37 {
    private static final Pattern PATRON_CODIGO = Pattern.compile("^[A-Z]{2}[0-9]{4}$");

    static boolean esCodigoValido(String codigo) {
        Matcher matcher = PATRON_CODIGO.matcher(codigo);
        return matcher.matches();
    }

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            while (true) {
                System.out.print("Código (escribe SALIR para terminar): ");
                String codigo = teclado.nextLine().trim();
                if (codigo.equalsIgnoreCase("SALIR")) break;
                System.out.println(esCodigoValido(codigo) ? "Válido" : "No válido");
            }
        }
    }
}
