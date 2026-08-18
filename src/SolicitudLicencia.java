import java.util.ArrayList;
import java.util.List;

public class SolicitudLicencia {
    private int idSolicitud;
    private String estado;
    private Ciudadano ciudadano;
    private TipoLicencia tipoLicencia;
    private Pago pago;
    private List<Requisito> requisitos;
    private List<ExamenConduccion> examenes;

    public SolicitudLicencia(int idSolicitud, Ciudadano ciudadano, TipoLicencia tipoLicencia, Pago pago) {
        this.idSolicitud = idSolicitud;
        this.ciudadano = ciudadano;
        this.tipoLicencia = tipoLicencia;
        this.pago = pago;
        this.estado = "EN_PROCESO";
        this.requisitos = new ArrayList<>();
        this.examenes = new ArrayList<>();
    }
    public void consultarEstadoTramite(SolicitudLicencia solicitud) {
    System.out.println("Estado del trámite: " + this.getEstado());
}
    public void agregarRequisito(Requisito requisito) {
        this.requisitos.add(requisito);
    }

    public void agregarExamen(ExamenConduccion examen) {
        this.examenes.add(examen);
    }

    public boolean evaluarElegibilidad() {
        if (!pago.validar()) {
            System.out.println("Pendiente: Pago no registrado.");
            return false;
        }

        for (Requisito req : requisitos) {
            if (!req.validar()) {
                System.out.println("Pendiente: Requisito incompleto o documento inválido -> " + req.getNombre());
                return false;
            }
        }

        for (ExamenConduccion ex : examenes) {
            if (!ex.validar()) {
                System.out.println("Reprobado: Examen de " + ex.getTipo() + " (Calificación: " + ex.getCalificacion() + ")");
                return false;
            }
        }

        this.estado = "APROBADO";
        return true;
    }

    public int getIdSolicitud() { return idSolicitud; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Ciudadano getCiudadano() { return ciudadano; }
    public TipoLicencia getTipoLicencia() { return tipoLicencia; }
}