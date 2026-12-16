/*

Crea una clase Producto con los siguientes atributos privados:
●	nombre (String).
●	precio (double).
●	stock (int).
Implementa:
1.	Un constructor con los tres parámetros.
2.	Getters para todos los atributos.
3.	Un setter para el nombre.
4.	Un setter para el precio que no permita valores negativos.
5.	Un setter para el stock que no permita valores negativos.
6.	Un método calcularValorStock() que devuelva el valor económico de las unidades disponibles.
En main:
●	Crea tres productos.
●	Modifica el precio y el stock de uno de ellos.
●	Intenta establecer un precio negativo.
●	Muestra el valor del inventario de cada producto.

*/
package Ejercicio26;

/**
 *
 * @author mai_n
 */
public class Producto {
    // atributos
    private String nombre;
    private double precio;
    private int stock;
    
    // constructor con datos productos
    public Producto(String nombre, double precio, int stock) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    // Getter para tener nombre
    public String getNombre(){
        return nombre;
    }
    // Getter para tener precio 
    public double getPrecio(){
        return precio;
    }
    // Getter para tener stock
    public int getStock(){
        return stock;
    }
    
    // Setter para modificar nombre
    public void setNombre(String nombre) {
    this.nombre = nombre;
}
    // Setter para modificar precio mayor que cero
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: el precio no puede ser negativo.");
        }
    }

    // Setter para modificar stock mayor que cero
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: el stock no puede ser negativo.");
        }
    }
    
    // calcular valor economico 
    public double calcularValorStock() {
        return precio * stock;
    }
    
}
