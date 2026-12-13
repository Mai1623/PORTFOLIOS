/*

Crea una clase CuentaBancaria con los siguientes atributos privados:
    ●	titular (String).
    ●	saldo (double).
Implementa:
    1.	Un constructor que inicialice el titular y el saldo.
    2.	Un getter para el titular.
    3.	Un getter para el saldo.
    4.	Un método ingresar(double cantidad).
    5.	Un método retirar(double cantidad).
    6.	Un método mostrarInformacion().
Condiciones:
    ●	No se permiten ingresos de cantidades iguales o inferiores a cero.
    ●	No se permiten retiradas de cantidades iguales o inferiores a cero.
    ●	No se puede retirar más dinero del disponible.
    ●	No debe existir un setter para el saldo.
En main, crea una cuenta y prueba diferentes operaciones.
Pregunta de reflexión: ¿Por qué es mejor utilizar ingresar() y retirar() que permitir modificar directamente el saldo?


*/
package Ejercicio27;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // crear una cuenta bancaria
        CuentaBancaria cuenta1 = new CuentaBancaria("Ana", 500);

        // mostrar la informacion inicial
        System.out.println("INFORMACION INICIAL");
        cuenta1.mostrarInformacion();

        // un ingreso valido
        System.out.println("REALIZAR INGRESO");
        cuenta1.ingresar(200);

        // ingresar una cantidad negativa
        System.out.println("INGRESO NEGATIVO");
        cuenta1.ingresar(-50);

        // una retirada válida
        System.out.println("REALIZAR RETIRADA");
        cuenta1.retirar(100);

        // intentar retirar mas dinero del disponible
        System.out.println("RETIRADA EXCESIVA");
        cuenta1.retirar(1000);

        // intentar retirar una cantidad negativa
        System.out.println("RETIRADA NEGATIVA");
        cuenta1.retirar(-20);

        // mostrar el saldo final
        System.out.println("INFORMACION FINAL");
        cuenta1.mostrarInformacion();

    }
}

