package model.acciones.decoradores;

import model.acciones.Accion;

// Este decorador mejora la accion cuando el atacante destaca por agilidad.
public class BendecidoPorHermes extends AccionDecorator {

    private int agilidadDelAtacante;

    public BendecidoPorHermes(Accion accion, int agilidadDelAtacante) {
        super(accion);
        this.agilidadDelAtacante = agilidadDelAtacante;
    }

    @Override
    public int getDaño() {
        // La idea es que un personaje agil saque mas partido a la misma accion.
        if (agilidadDelAtacante > 60) {
            return (int)(accionEnvuelta.getDaño() * 1.25);
        }
        return accionEnvuelta.getDaño();
    }

    @Override
    public String getDescripcion() {
        return accionEnvuelta.getDescripcion() + " [bendecido por Hermes]";
    }
}
