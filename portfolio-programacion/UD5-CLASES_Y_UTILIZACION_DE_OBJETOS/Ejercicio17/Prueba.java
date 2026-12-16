/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio17;

/**
 *
 * @author 06_1DAW
 */
import java.util.*;

public class Prueba {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        String nombre = teclado.nextLine();
        int maximo=teclado.nextInt();
        Random generador = new Random();
        int numero = generador.nextInt(maximo + 1);
        
        System.out.println(nombre);
        System.out.println(numero);
      
    }
}
