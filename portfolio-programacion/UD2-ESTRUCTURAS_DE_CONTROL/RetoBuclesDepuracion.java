/** Reto de bucles: for, while y do-while con límites, break y continue. */
public class RetoBuclesDepuracion {
    private static final int SENTINELA = Integer.MIN_VALUE;

    static class Resumen {
        final int cantidad;
        final int suma;
        Resumen(int cantidad, int suma) { this.cantidad = cantidad; this.suma = suma; }
        @Override public String toString() { return "cantidad=" + cantidad + ", suma=" + suma; }
    }

    static Resumen resumir(int[] valores) {
        int cantidad = 0, suma = 0;
        for (int valor : valores) {
            if (valor == SENTINELA) break; // El centinela marca el final de los datos.
            if (valor < -50 || valor > 60) continue; // Se ignoran mediciones fuera de rango.
            cantidad++;
            suma += valor;
        }
        return new Resumen(cantidad, suma);
    }

    static int buscarPrimeroMayorQue(int[] valores, int limite) {
        int i = 0;
        while (i < valores.length && valores[i] <= limite) i++;
        return i < valores.length ? i : -1;
    }

    static int sumarHastaCero(int[] valores) {
        int i = 0, suma = 0;
        do {
            if (i >= valores.length) break; // Protege también el array vacío.
            int valor = valores[i++];
            if (valor < 0) continue; // Los negativos no cuentan.
            if (valor == 0) break; // Cero termina la secuencia.
            suma += valor;
        } while (i < valores.length);
        return suma;
    }

    public static void main(String[] args) {
        int[] mediciones = {18, -99, 23, 0, 45, SENTINELA, 12};
        System.out.println("Resumen: " + resumir(mediciones));
        System.out.println("Índice > 20: " + buscarPrimeroMayorQue(mediciones, 20));
        System.out.println("Suma hasta cero: " + sumarHastaCero(mediciones));
        System.out.println("Array vacío: " + sumarHastaCero(new int[0]));
    }
}
