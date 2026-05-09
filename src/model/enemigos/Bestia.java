package model.enemigos;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.estrategias.EstrategiaSalvaje;

// Producto abstracto Bestia de cada panteon
public abstract class Bestia extends Enemigo {

    protected Bestia(String nombre, String panteon, int vidaMax, int fuerza, int resistencia,
            int agilidad, int puntosOtorgados) {
        super(nombre, panteon, "Bestia", vidaMax, fuerza, resistencia, agilidad, puntosOtorgados,
                new EstrategiaSalvaje());
    }

    @Override
    protected Accion elegirAccionBase() {
        return new AtaqueFisico();
    }
}
