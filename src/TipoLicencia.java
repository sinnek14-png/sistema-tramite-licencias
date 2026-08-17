public class TipoLicencia {
    private int idTipoLicencia;
    private String nombre;
    private int vigenciaAnios;
    private double costo;

    public TipoLicencia(int idTipoLicencia, String nombre, int vigenciaAnios, double costo) {
        this.idTipoLicencia = idTipoLicencia;
        this.nombre = nombre;
        this.vigenciaAnios = vigenciaAnios;
        this.costo = costo;
    }

    public int getIdTipoLicencia() { return idTipoLicencia; }
    public String getNombre() { return nombre; }
    public int getVigenciaAnios() { return vigenciaAnios; }
    public double getCosto() { return costo; }
}