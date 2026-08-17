public class Ciudadano extends Persona {
    private String direccion;
    private String telefono;

    public Ciudadano(int idPersona, String nombre, String apellidos, String curp, String correo, String direccion, String telefono) {
        super(idPersona, nombre, apellidos, curp, correo);
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void consultarEstadoTramite(SolicitudLicencia solicitud) {
        System.out.println("Ciudadano " + obtenerNombreCompleto() + 
                           " consulta folio " + solicitud.getIdSolicitud() + 
                           " | Estado: " + solicitud.getEstado());
    }

    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
}