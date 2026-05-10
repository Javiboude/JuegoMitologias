package model.acciones.decoradores;

import model.acciones.Accion;

// Este decorador aumenta el dano si el atacante tiene bastante fuerza.
public class BendecidoPorAtenea extends AccionDecorator{

	private int fuerzaDelAtacante;
	
    public BendecidoPorAtenea(Accion accion, int fuerzaDelAtacante) {
        super(accion);
        this.fuerzaDelAtacante = fuerzaDelAtacante;
    }
    
    @Override
    public int getDaño() {
        // Solo aplico el bonus si de verdad se cumple la condicion del atributo.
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

