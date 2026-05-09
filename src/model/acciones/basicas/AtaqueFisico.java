package model.acciones.basicas;

import model.acciones.Accion;

//Clase ataque fisico
public class AtaqueFisico implements Accion {

	@Override
	public int getDaño() {
		return 10;
	}

	@Override
	public String getDescripcion() {
		return "ataque físico";
	}
}
