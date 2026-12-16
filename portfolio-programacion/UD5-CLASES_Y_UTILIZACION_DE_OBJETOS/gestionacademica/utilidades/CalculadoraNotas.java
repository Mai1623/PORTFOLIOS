package gestionacademica.utilidades;

import gestionacademica.modelo.Alumno;

public class CalculadoraNotas {
    public static double calcularMedia(Alumno[] alumnos) {
        if (alumnos == null || alumnos.length == 0) return 0;

        double suma = 0;
        for (Alumno alumno : alumnos) suma += alumno.getNota();
        return suma / alumnos.length;
    }
}
