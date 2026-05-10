package model.estrategias;

import model.acciones.Accion;
import model.personaje.Personaje;

// Esta interfaz define la forma de decidir una accion segun un estilo de combate.
public interface EstrategiaCombate {
    Accion decidirAccion(Personaje yo, Personaje rival);
}
