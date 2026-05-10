package model.acciones.basicas;

import model.acciones.Accion;

// Esta accion sirve para recuperar vida durante el combate.
public class UsarPocion implements Accion {

    private static final int CURACION = 20;

    @Override
    public int getDaño() {
        return 0;
    }

    public int getCuracion() {
        return CURACION;
    }

    @Override
    public String getDescripcion() {
        return "usar poción (+" + CURACION + " vida)";
    }
}
