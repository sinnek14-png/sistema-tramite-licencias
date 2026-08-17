public class Pago implements Validable {
    private int idPago;
    private double monto;
    private String folio;
    private boolean pagado;

    public Pago(int idPago, double monto, String folio) {
        this.idPago = idPago;
        this.monto = monto;
        this.folio = folio;
        this.pagado = false;
    }

    public void registrarPago() {
        this.pagado = true;
        System.out.println("Pago registrado exitosamente con Folio: " + folio);
    }

    @Override
    public boolean validar() {
        return pagado;
    }

    public int getIdPago() { return idPago; }
    public double getMonto() { return monto; }
    public String getFolio() { return folio; }
    public boolean isPagado() { return pagado; }
}