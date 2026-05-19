package core;

import java.util.ArrayList;

public class GestorFinanzas {

    private ArrayList<Movimiento> movimientos;

    public GestorFinanzas() {
        movimientos = new ArrayList<>();
    }

    public void agregarMovimiento(Movimiento movimiento) {
        movimientos.add(movimiento);
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }
}
