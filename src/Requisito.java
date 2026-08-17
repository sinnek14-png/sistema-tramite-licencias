public class Requisito implements Validable {
    private int idRequisito;
    private String nombre;
    private boolean obligatorio;
    private DocumentoAdjunto documento;

    public Requisito(int idRequisito, String nombre, boolean obligatorio) {
        this.idRequisito = idRequisito;
        this.nombre = nombre;
        this.obligatorio = obligatorio;
    }

    public void adjuntarDocumento(DocumentoAdjunto doc) {
        this.documento = doc;
    }

    @Override
    public boolean validar() {
        if (!obligatorio) return true;
        return documento != null && documento.validar();
    }

    public int getIdRequisito() { return idRequisito; }
    public String getNombre() { return nombre; }
    public boolean isObligatorio() { return obligatorio; }
    public DocumentoAdjunto getDocumento() { return documento; }
}