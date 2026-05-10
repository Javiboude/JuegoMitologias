package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.personaje.Personaje;

// Esta estrategia representa un estilo directo y ofensivo.
public class EstrategiaBelica implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        return new AtaqueFisico();
    }
}
