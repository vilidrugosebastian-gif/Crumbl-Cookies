package modelo;

public class Empleado extends Persona {

    private String dni;
    private String telefono;
    private String correo;
    private String direccion;
    private String cargo;
    private double sueldo;

    public Empleado() {
        super();
    }

    public Empleado(int id, String nombre, String apellido, String dni, String telefono,
                    String correo, String direccion, String cargo, double sueldo) {
        super(id, nombre, apellido);
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    // Getters y Setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + cargo;
    }
}