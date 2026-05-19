package core;

public abstract class Movimiento {

    private String descripcion;
    private double monto;
    private String fecha;

    public Movimiento(String descripcion, double monto, String fecha) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public abstract String getTipo();
    
    public abstract String getDetalleEspecifico();
}
