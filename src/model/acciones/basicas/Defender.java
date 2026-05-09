package model.acciones.basicas;

import model.acciones.Accion;

//Clase defender
public class Defender implements Accion {

    @Override
    public int getDaño() {
        return 0;
    }

    @Override
    public String getDescripcion() {
        return "defender";
    }
}
