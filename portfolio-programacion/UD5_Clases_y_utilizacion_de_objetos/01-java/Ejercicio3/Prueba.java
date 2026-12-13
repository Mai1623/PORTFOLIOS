/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**

    @author 06_1DAW
 
 */
public class Prueba {
    public static void main(String[] args) {
       
        CuentaBancaria c1 = new CuentaBancaria();
        CuentaBancaria c2 = new CuentaBancaria("Paco", 18);
        
        
        c1.ingresar(100);
        
        c1.mostrarSaldo();
        c2.mostrarSaldo();
        
    }
    
}

