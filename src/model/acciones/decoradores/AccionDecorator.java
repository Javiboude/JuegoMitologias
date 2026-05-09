package model.acciones.decoradores;

import model.acciones.Accion;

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
