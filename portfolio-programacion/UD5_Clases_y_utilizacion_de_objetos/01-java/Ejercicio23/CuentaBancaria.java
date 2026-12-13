/*

Crea una clase CuentaBancaria con los atributos:
●	titular (String).
●	saldo (double).
Implementa un constructor que reciba ambos valores y aplique las siguientes condiciones:
●	El titular no puede ser una cadena vacía.
●	El saldo inicial no puede ser negativo.
●	Si el titular no es válido, se asignará «Titular desconocido».
●	Si el saldo es negativo, se inicializará a 0.
Añade un método mostrarCuenta() que muestre los datos de la cuenta.
En el método main, crea varias cuentas, incluyendo algunas con datos incorrectos, para comprobar que la validación funciona.
Objetivo: utilizar el constructor para garantizar que los objetos comienzan con un estado válido.


*/
package Ejercicio23;

/**
 *
 * @author mai_n
 */

public class CuentaBancaria {
    //atributos
    String titular;
    double saldo;
    
    // constructor que recibe datos
    public CuentaBancaria(String titular, double saldo) {

        // comprobar que el titular no esta vacío
        if (titular == null || titular.trim().isEmpty()) {
            this.titular = "Titular desconocido";
        } else {
            this.titular = titular;
        }

        // comprobar que el saldo no sea negativo
        if (saldo < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }
    // metodo mostrar datos
    public void mostrarCuenta() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo + " euros");
    }
}
