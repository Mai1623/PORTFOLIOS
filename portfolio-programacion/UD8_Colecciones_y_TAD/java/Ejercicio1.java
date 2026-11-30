import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        // Guardamos cinco números en una lista.
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce un número: ");
            numeros.add(teclado.nextInt());
        }

        Iterator<Integer> iterador = numeros.iterator();
        int suma = 0;

        while (iterador.hasNext()) {
            int numero = iterador.next();
            System.out.println(numero);
            suma = suma + numero;
        }

        System.out.println("Suma: " + suma);
        teclado.close();
    }
}
