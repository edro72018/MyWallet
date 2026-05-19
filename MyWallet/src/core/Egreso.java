package core;

public class Egreso extends Movimiento {

    private int prioridad;

    public Egreso(String descripcion, double monto, String fecha, int prioridad) {
        super(descripcion, monto, fecha);
        this.prioridad = prioridad;
    }

    public int getPrioridad() { return prioridad; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }

    @Override
    public String getTipo() { return "Egreso"; }

    @Override
    public String getDetalleEspecifico() { return "Prioridad: " + prioridad; }
}
