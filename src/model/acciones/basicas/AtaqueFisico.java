package model.acciones.basicas;

import model.acciones.Accion;

// Esta es la accion basica de ataque fisico.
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
