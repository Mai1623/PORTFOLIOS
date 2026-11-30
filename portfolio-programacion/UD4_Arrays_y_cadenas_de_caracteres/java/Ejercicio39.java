import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ejercicio39 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un código postal de cinco cifras: ");
        String codigoPostal = teclado.nextLine();

        // Comprobamos que el código tenga cinco cifras.
        Pattern patron = Pattern.compile("\\d{5}");
        Matcher resultado = patron.matcher(codigoPostal);

        if (resultado.matches()) {
            System.out.println("El código postal es correcto.");
        } else {
            System.out.println("El código postal debe tener cinco cifras.");
        }

        teclado.close();
    }
}
