import java.util.Scanner;

public class PruebaPersona {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Introduce la edad: ");
        int edad = teclado.nextInt();

        // Creamos un objeto Persona con los datos introducidos.
        Persona persona = new Persona(nombre, edad);
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.getEdad());

        System.out.print("Introduce la nueva edad: ");
        persona.setEdad(teclado.nextInt());
        System.out.println("Edad actualizada: " + persona.getEdad());

        teclado.close();
    }
}
