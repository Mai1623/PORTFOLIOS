/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio14;

/**
 *
 * @author 06_1DAW
 */
public class Prueba {
    public static void main(String[] args) {
        Producto producto1 = new Producto();
        Producto producto2 = new Producto();
        
        producto1.nombre = "Bici";
        producto2.nombre = "Moto";
        
        producto2.stock = producto2.stock + 5;
        
        
        producto1.mostrarInformacion();
        System.out.println("Referencia: " + producto1);
        
        producto2.mostrarInformacion();
        System.out.println("Referencia: " + producto2);
    }
}
