package model.acciones.decoradores;

import model.acciones.Accion;

// Esta clase base me permite envolver una accion y modificarla sin tocar la original.
public abstract class AccionDecorator implements Accion {

    protected Accion accionEnvuelta;

    public AccionDecorator(Accion accion) {
        this.accionEnvuelta = accion;
    }

    @Override
    public int getDaño() {
        return accionEnvuelta.getDaño();
    }

    @Override
    public String getDescripcion() {
        return accionEnvuelta.getDescripcion();
    }
}
