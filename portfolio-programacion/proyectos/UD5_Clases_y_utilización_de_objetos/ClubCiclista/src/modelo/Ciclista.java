/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package modelo;

/**
 *
 * @author 15_1DAW
 */
public class Ciclista {
    private String nombre;
    private int edad;
    private Bicicleta bicicleta;
    private static int totalCiclistas = 0;
    
    public Ciclista(String nombre, int edad, Bicicleta bicicleta){
    this.nombre = nombre;
    if (edad >= 16){
    this.edad = edad;
    }else {
        System.out.println("No tienes la edad para ser Ciclista");
    }
    
    if (bicicleta != null){
    this.bicicleta = bicicleta;
    }else{
        System.out.println("El ciclista tiene que tener una bici");
    }
    totalCiclistas++;
    }
    
    public String getNombre(){
    return nombre;
    }
    public int getEdad(){
    return edad;
    }
    
    public Bicicleta getBicicleta(){
    return bicicleta;
    }
    public static int getTotalCiclistas(){
    return totalCiclistas;
    }
    public void mostrarInformacion() {
        System.out.println("CICLISTA");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Bicicleta asignada: " + bicicleta.getMarca() + " " + bicicleta.getModelo());
    }
    
}
