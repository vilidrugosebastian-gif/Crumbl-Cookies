package modelo;

/**
 * Clase Cliente que hereda de Persona.
 * Agrega atributos específicos del cliente.
 */
public class Cliente extends Persona {

    private String telefono;
    private String correo;
    private String genero;
    private String alergias;

    public Cliente() {
        super(); // Llama al constructor vacío de Persona
    }

    public Cliente(int id, String nombre, String apellido, String telefono, String correo, String genero, String alergias) {
        super(id, nombre, apellido); // Llama al constructor de Persona
        this.telefono = telefono;
        this.correo = correo;
        this.genero = genero;
        this.alergias = alergias;
    }

    // Getters y Setters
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + telefono;
    }
}