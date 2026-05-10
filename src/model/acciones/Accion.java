package model.acciones;

// Esta interfaz define cualquier accion que pueda aparecer en combate.
// Todas las acciones comparten dano base y una descripcion.
public interface Accion {

	int getDaño();

	String getDescripcion();
}
