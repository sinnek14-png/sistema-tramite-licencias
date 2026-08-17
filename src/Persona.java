public abstract class Persona {
    private int idPersona;
    private String nombre;
    private String apellidos;
    private String curp;
    private String correo;

    public Persona(int idPersona, String nombre, String apellidos, String curp, String correo) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.curp = curp;
        this.correo = correo;
    }

    public String obtenerNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public boolean validarCurp() {
        return curp != null && curp.length() == 18;
    }

    public int getIdPersona() { return idPersona; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getCurp() { return curp; }
    public String getCorreo() { return correo; }
}