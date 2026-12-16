/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio23;

/**
 *
 * @author mai_n
 */

public class Prueba {
    public static void main(String[] args) {
        // crear cuenta con datos con nombres y sin nombres
        CuentaBancaria c1 = new CuentaBancaria("Carlos", 1500);
        CuentaBancaria c2 = new CuentaBancaria("Ana", -200);
        CuentaBancaria c3 = new CuentaBancaria("", 500);
        CuentaBancaria c4 = new CuentaBancaria("", -100);
        
        // mostrar cuentas bancarias
        c1.mostrarCuenta();
        c2.mostrarCuenta();
        c3.mostrarCuenta();
        c4.mostrarCuenta();
        
    }
}
