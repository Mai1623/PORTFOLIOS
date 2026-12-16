import java.util.Locale;
import java.util.Scanner;

/*
 * Solicita un archivo y comprueba las extensiones indicadas en el enunciado:
 * .pdf, .jpg, .png y .txt.
 */
public class Ejercicio30 {
    private static final String[] EXTENSIONES_PERMITIDAS = {".pdf", ".jpg", ".png", ".txt"};

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce el nombre del archivo: ");
        String nombreArchivo = teclado.nextLine().trim();
        teclado.close();

        if (nombreArchivo.isEmpty()) {
            System.out.println("El nombre del archivo no puede estar vacío.");
            return;
        }

        String nombreNormalizado = nombreArchivo.toLowerCase(Locale.ROOT);
        int posicionPunto = nombreNormalizado.lastIndexOf('.');
        if (posicionPunto < 0 || posicionPunto == nombreNormalizado.length() - 1) {
            System.out.println("La extensión no está permitida.");
            return;
        }

        String extension = nombreNormalizado.substring(posicionPunto);
        for (String extensionPermitida : EXTENSIONES_PERMITIDAS) {
            if (extension.equals(extensionPermitida)) {
                System.out.println("Tipo de archivo permitido: " + extension);
                return;
            }
        }

        System.out.println("La extensión " + extension + " no está permitida.");
    }
}
