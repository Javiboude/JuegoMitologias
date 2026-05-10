package model.acciones.decoradores;

import model.acciones.Accion;

// Este decorador hace la accion mas peligrosa, pero tambien tiene coste propio.
public class MalditoPorHades extends AccionDecorator {

    private static final int DANO_PROPIO = 5;

    public MalditoPorHades(Accion accion) {
        super(accion);
    }

    @Override
    public int getDaño() {
        return accionEnvuelta.getDaño() + 8;
    }

    public int getDañoPropio() {
        return DANO_PROPIO;
    }

    @Override
    public String getDescripcion() {
        return accionEnvuelta.getDescripcion() + " [maldito por Hades -" + DANO_PROPIO + " vida propia]";
    }
}
