/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio20;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear tres productos
        Producto p1 = new Producto("Ordenador", 800, 10);
        Producto p2 = new Producto("Ratón", 20, 15);
        Producto p3 = new Producto("Teclado", 30, 8);

        // Para imprimir nombre
        System.out.println(p1.nombre);
        
        // Para imprimir referencia
        
        // Mostrar los datos
        p1.mostrarDatos();
        p2.mostrarDatos();
        p3.mostrarDatos();
    }
}
