public class ServidorPublico extends Persona {
    private String numEmpleado;
    private String areaAtencion;

    public ServidorPublico(int idPersona, String nombre, String apellidos, String curp, String correo, String numEmpleado, String areaAtencion) {
        super(idPersona, nombre, apellidos, curp, correo);
        this.numEmpleado = numEmpleado;
        this.areaAtencion = areaAtencion;
    }

    public void dictaminarSolicitud(SolicitudLicencia solicitud, String nuevoEstado) {
        solicitud.setEstado(nuevoEstado);
        System.out.println("El servidor público " + getNombre() + 
                           " ha actualizado el trámite a: " + nuevoEstado);
    }

    public String getNumEmpleado() { return numEmpleado; }
    public String getAreaAtencion() { return areaAtencion; }
}