/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package modelo;

/**
 *
 * @author 15_1DAW
 */
public class Ruta {

    // Atributos
    private String nombre;
    private double distancia;
    private double desnivel;
    private TipoDificultad dificultad;
    private TipoRuta tipoRuta;
    private static int totalRutas = 0;

    // Constructor
    public Ruta(String nombre, double distancia, double desnivel,
            TipoDificultad dificultad, TipoRuta tipoRuta) {

        this.nombre = nombre;

        if (distancia > 0) {
            this.distancia = distancia;
        } else {
            System.out.println("La distancia tiene que ser mayor que 0");
        }

        if (desnivel > 0) {
            this.desnivel = desnivel;
        } else {
            System.out.println("El desnivel tiene que ser mayor que 0");
        }

        this.dificultad = dificultad;
        this.tipoRuta = tipoRuta;

        totalRutas++;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getDesnivel() {
        return desnivel;
    }

    public TipoDificultad getDificultad() {
        return dificultad;
    }

    public TipoRuta getTipoRuta() {
        return tipoRuta;
    }

    public static int getTotalRutas() {
        return totalRutas;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDistancia(double distancia) {
        if (distancia > 0) {
            this.distancia = distancia;
        } else {
            System.out.println("La distancia tiene que ser mayor que 0");
        }
    }

    public void setDesnivel(double desnivel) {
        if (desnivel > 0) {
            this.desnivel = desnivel;
        } else {
            System.out.println("El desnivel tiene que ser mayor que 0");
        }
    }

    public void setDificultad(TipoDificultad dificultad) {
        this.dificultad = dificultad;
    }

    public void setTipoRuta(TipoRuta tipoRuta) {
        this.tipoRuta = tipoRuta;
    }

    public void mostrarInformacion() {
        System.out.println("RUTA");
        System.out.println("Nombre: " + nombre);
        System.out.println("Distancia: " + distancia + " km");
        System.out.println("Desnivel: +" + desnivel + " m");
        System.out.println("Dificultad: " + dificultad);
        System.out.println("Tipo de ruta: " + tipoRuta);
    }
}
