package model.acciones.decoradores;

import model.acciones.Accion;

public class BendecidoPorAtenea extends AccionDecorator{

	private int fuerzaDelAtacante;
	
    public BendecidoPorAtenea(Accion accion, int fuerzaDelAtacante) {
        super(accion);
        this.fuerzaDelAtacante = fuerzaDelAtacante;
    }
    
    @Override
    public int getDaño() {
        if (fuerzaDelAtacante > 70) {
            return (int)(accionEnvuelta.getDaño() * 1.5);
        }
        return accionEnvuelta.getDaño();
    }

    @Override
    public String getDescripcion() {
        return accionEnvuelta.getDescripcion() + " [bendecido por Atenea]";
    }
}

