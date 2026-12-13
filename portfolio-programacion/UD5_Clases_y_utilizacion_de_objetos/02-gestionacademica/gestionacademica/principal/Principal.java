package gestionacademica.principal;

import gestionacademica.modelo.Alumno;
import gestionacademica.utilidades.CalculadoraNotas;

public class Principal {
    public static void main(String[] args) {
        Alumno[] alumnos = {
            new Alumno("Pepe", 5.5),
            new Alumno("Patxi", 8.3),
            new Alumno("Elias", 10)
        };

        for (Alumno alumno : alumnos) alumno.mostrarInformacion();
        System.out.printf("Media del grupo: %.2f%n", CalculadoraNotas.calcularMedia(alumnos));
    }
}
