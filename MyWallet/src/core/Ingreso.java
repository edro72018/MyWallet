package core;

public class Ingreso extends Movimiento {

    private String fuente;

    public Ingreso(String descripcion, double monto, String fecha, String fuente) {
        super(descripcion, monto, fecha);
        this.fuente = fuente;
    }

    public String getFuente() { return fuente; }
    public void setFuente(String fuente) { this.fuente = fuente; }

    @Override
    public String getTipo() { return "Ingreso"; }

    @Override
    public String getDetalleEspecifico() { return "Fuente: " + fuente; }
}
