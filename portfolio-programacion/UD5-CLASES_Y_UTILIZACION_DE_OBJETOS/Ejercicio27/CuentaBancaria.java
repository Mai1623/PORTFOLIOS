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

public class CuentaBancaria {
    // atributos privados
    private String titular;
    private double saldo;
    
    // constructor
    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    
    // Getter para consultar el titular
    public String getTitular() {
        return titular;
    }

    // Getter para consultar el saldo
    public double getSaldo() {
        return saldo;
    }
    
    // metodo para ingresar dinero
    public void ingresar(double cantidad) {

    // comprobar que la cantidad sea mayor que cero
    if (cantidad > 0) {
        // sumar la cantidad al saldo actual
        saldo = saldo + cantidad;
        System.out.println("Ingreso realizado correctamente.");
        } else {
        System.out.println("Error: la cantidad debe ser mayor que cero.");
        }
    }
        // metodo para retirar dinero
    public void retirar(double cantidad) {

        // comprobar que la cantidad sea mayor que cero
        if (cantidad > 0) {
            // comprobar que haya suficiente dinero
            if (cantidad <= saldo) {
                // restar la cantidad al saldo
                saldo = saldo - cantidad;
                System.out.println("Retirada realizada correctamente.");
            } else {
                System.out.println("Error: no hay suficiente saldo.");
                }
            } else {
                System.out.println("Error: la cantidad debe ser mayor que cero.");
        }
    }
    // metodo para mostrar la información de la cuenta
        public void mostrarInformacion() {
            System.out.println("Titular: " + titular);
            System.out.println("Saldo: " + saldo + " euros");
        }
    
}
