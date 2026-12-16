/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio15;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear dos cuentas
        CuentaBancaria c1 = new CuentaBancaria();
        CuentaBancaria c2 = new CuentaBancaria();

        // Asignar datos a la primera cuenta
        c1.titular = "Ana";
        c1.numeroCuenta = "001";
        c1.saldo = 500;

        // Asignar datos a la segunda cuenta
        c2.titular = "Luis";
        c2.numeroCuenta = "002";
        c2.saldo = 200;

        // Ingresar 100 euros en la primera cuenta
        c1.ingresar(100);

        // Retirar 50 euros de la segunda cuenta
        c2.retirar(50);

        // Mostrar el saldo de ambas cuentas
        c1.mostrarSaldo();
        c2.mostrarSaldo();

        // Intentar retirar más dinero del disponible
        c2.retirar(500);

        // Mostrar el saldo después del intento
        c2.mostrarSaldo();
    }
}
