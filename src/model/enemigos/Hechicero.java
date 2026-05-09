package model.enemigos;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueMagico;
import model.estrategias.EstrategiaHeretica;

// Producto abstracto Hechicero de cada panteon
public abstract class Hechicero extends Enemigo {

    protected Hechicero(String nombre, String panteon, int vidaMax, int fuerza, int resistencia,
            int agilidad, int puntosOtorgados) {
        super(nombre, panteon, "Hechicero", vidaMax, fuerza, resistencia, agilidad, puntosOtorgados,
                new EstrategiaHeretica());
    }

    @Override
    protected Accion elegirAccionBase() {
        return new AtaqueMagico();
    }
}
