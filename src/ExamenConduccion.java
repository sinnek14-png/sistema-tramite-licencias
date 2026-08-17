public class ExamenConduccion implements Validable {
    private int idExamen;
    private String tipo;
    private double calificacion;

    public ExamenConduccion(int idExamen, String tipo) {
        this.idExamen = idExamen;
        this.tipo = tipo;
        this.calificacion = 0.0;
    }

    public void calificar(double nota) {
        this.calificacion = nota;
    }

    @Override
    public boolean validar() {
        return calificacion >= 8.0;
    }

    public int getIdExamen() { return idExamen; }
    public String getTipo() { return tipo; }
    public double getCalificacion() { return calificacion; }
}