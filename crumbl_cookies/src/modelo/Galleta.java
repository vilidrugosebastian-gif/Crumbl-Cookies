package modelo;

/**
 * Clase que representa una galleta en el inventario.
 */
public class Galleta {

    private int idGalleta;
    private String nombre;
    private String sabor;
    private double precio;
    private int stock;

    public Galleta() {
    }

    public Galleta(int idGalleta, String nombre, String sabor, double precio, int stock) {
        this.idGalleta = idGalleta;
        this.nombre = nombre;
        this.sabor = sabor;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y Setters
    public int getIdGalleta() {
        return idGalleta;
    }

    public void setIdGalleta(int idGalleta) {
        this.idGalleta = idGalleta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return nombre + " (" + sabor + ")";
    }
}