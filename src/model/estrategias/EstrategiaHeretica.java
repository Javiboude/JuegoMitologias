package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueMagico;
import model.personaje.Personaje;

// Esta estrategia encaja con enemigos centrados en ataques magicos.
public class EstrategiaHeretica implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        return new AtaqueMagico();
    }
}
