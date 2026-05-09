package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueMagico;
import model.personaje.Personaje;

// Patrón Strategy - ConcreteStrategy (usada por Hechiceros: siempre ataca con magia)
public class EstrategiaHeretica implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        return new AtaqueMagico();
    }
}
