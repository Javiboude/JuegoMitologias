package model.acciones.basicas;

import model.acciones.Accion;

//Clase ataque magico
public class AtaqueMagico implements Accion {

    @Override
    public int getDaño() {
        return 8;
    }

    @Override
    public String getDescripcion() {
        return "ataque mágico";
    }
}
