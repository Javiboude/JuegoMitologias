package model.enemigos;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.estrategias.EstrategiaBelica;

// Esta clase abstracta representa el arquetipo guerrero en cualquier panteon.
public abstract class Guerrero extends Enemigo {

    protected Guerrero(String nombre, String panteon, int vidaMax, int fuerza, int resistencia,
            int agilidad, int puntosOtorgados) {
        super(nombre, panteon, "Guerrero", vidaMax, fuerza, resistencia, agilidad, puntosOtorgados,
                new EstrategiaBelica());
    }

    @Override
    protected Accion elegirAccionBase() {
        return new AtaqueFisico();
    }
}
