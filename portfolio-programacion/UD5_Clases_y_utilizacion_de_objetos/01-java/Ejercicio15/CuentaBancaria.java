/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio15;

/**
 *
 * @author mai_n
 */

public class CuentaBancaria {

    // Atributos
    String titular;
    String numeroCuenta;
    double saldo;

    // Método para ingresar dinero
    public void ingresar(double cantidad) {
        saldo = saldo + cantidad;
    }

    // Método para retirar dinero
    public void retirar(double cantidad) {

        if (cantidad <= saldo) {
            saldo = saldo - cantidad;
        } else {
            System.out.println("No hay saldo suficiente");
        }
    }

    // Método para mostrar el saldo
    public void mostrarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo + " euros");
        System.out.println("-------------------");
    }
}
