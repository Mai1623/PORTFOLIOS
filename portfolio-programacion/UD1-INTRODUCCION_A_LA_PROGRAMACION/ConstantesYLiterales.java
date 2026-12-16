/** Evidencia RA1f: constantes con nombre y ausencia de literales mágicos repetidos. */
public class ConstantesYLiterales {
    private static final double TIPO_IVA = 0.21;
    private static final String SIMBOLO_MONEDA = "€";

    public static void main(String[] args) {
        final double PRECIO_BASE = 50.00;
        double importeIva = PRECIO_BASE * TIPO_IVA;
        double total = PRECIO_BASE + importeIva;
        System.out.printf("Base: %.2f %s%n", PRECIO_BASE, SIMBOLO_MONEDA);
        System.out.printf("IVA (%.0f%%): %.2f %s%n", TIPO_IVA * 100, importeIva, SIMBOLO_MONEDA);
        System.out.printf("Total: %.2f %s%n", total, SIMBOLO_MONEDA);
    }
}
