import java.util.Scanner;
import java.util.regex.Pattern;

/** Valida usuario y contraseña e informa del resultado de cada regla. */
public class Ejercicio38 {
    private static final Pattern USUARIO = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]{4,11}$");
    private static final Pattern LONGITUD = Pattern.compile(".{8,}");
    private static final Pattern MAYUSCULA = Pattern.compile(".*[A-Z].*");
    private static final Pattern MINUSCULA = Pattern.compile(".*[a-z].*");
    private static final Pattern NUMERO = Pattern.compile(".*[0-9].*");
    private static final Pattern ESPECIAL = Pattern.compile(".*[!@#$%].*");

    static boolean cumple(Pattern patron, String texto) {
        return patron.matcher(texto).matches();
    }

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.print("Nombre de usuario: ");
            String usuario = teclado.nextLine();
            System.out.print("Contraseña: ");
            String clave = teclado.nextLine();

            boolean usuarioValido = cumple(USUARIO, usuario);
            boolean longitud = cumple(LONGITUD, clave);
            boolean mayuscula = cumple(MAYUSCULA, clave);
            boolean minuscula = cumple(MINUSCULA, clave);
            boolean numero = cumple(NUMERO, clave);
            boolean especial = cumple(ESPECIAL, clave);

            System.out.println("Usuario válido: " + usuarioValido);
            System.out.println("Mínimo 8 caracteres: " + longitud);
            System.out.println("Incluye mayúscula: " + mayuscula);
            System.out.println("Incluye minúscula: " + minuscula);
            System.out.println("Incluye número: " + numero);
            System.out.println("Incluye símbolo ! @ # $ %: " + especial);
            System.out.println("Registro " + (usuarioValido && longitud && mayuscula && minuscula && numero && especial ? "válido" : "no válido"));
        }
    }
}
