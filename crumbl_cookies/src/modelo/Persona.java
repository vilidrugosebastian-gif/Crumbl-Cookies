package modelo;

/**
 * Clase abstracta que representa a una persona genérica en el sistema.
 * Sirve como clase base para Cliente y Empleado.
 */
public abstract class Persona {

    // Atributos privados (regla del sílabo)
    private int id;
    private String nombre;
    private String apellido;

    // Constructor vacío (útil para frameworks o instanciaciones simples)
    public Persona() {
    }

    // Constructor con parámetros usando 'this'
    public Persona(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Método toString para imprimir en consola fácilmente
    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}