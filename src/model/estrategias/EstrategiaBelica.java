package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.personaje.Personaje;

// Patrón Strategy - ConcreteStrategy (usada por Guerreros: siempre ataca)
public class EstrategiaBelica implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        return new AtaqueFisico();
    }
}
