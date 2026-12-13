/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 
    @author 06_1DAW

*/

public class CuentaBancaria {
    String titular;
    double saldo;
   
    public CuentaBancaria(){
           
    }
    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    
    void ingresar(double cantidad){
        saldo = saldo + cantidad;
    }
    
    void mostrarSaldo(){
        System.out.println(titular + ": " + saldo + " euros");
    }
}