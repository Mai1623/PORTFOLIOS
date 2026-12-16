/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionacademica.modelo;

/**
 *
 * @author 06_1DAW
 */

public class Alumno {
    // atributos
    private String nombre;
    private double nota;
    
    // constructor
    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }
    
    //getter
    public String getNombre() {
        return nombre;
    }
    
    public double getNota() {
        return nota;
    }
    
    //mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);

    }
}
