public class DocumentoAdjunto implements Validable {
    private int idDocumento;
    private String nombreArchivo;
    private String rutaUrl;
    private String formato;

    public DocumentoAdjunto(int idDocumento, String nombreArchivo, String rutaUrl, String formato) {
        this.idDocumento = idDocumento;
        this.nombreArchivo = nombreArchivo;
        this.rutaUrl = rutaUrl;
        this.formato = formato;
    }

    @Override
    public boolean validar() {
        return rutaUrl != null && !rutaUrl.isEmpty() && 
              (formato.equalsIgnoreCase("PDF") || formato.equalsIgnoreCase("JPG") || formato.equalsIgnoreCase("PNG"));
    }

    public int getIdDocumento() { return idDocumento; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getRutaUrl() { return rutaUrl; }
    public String getFormato() { return formato; }
}