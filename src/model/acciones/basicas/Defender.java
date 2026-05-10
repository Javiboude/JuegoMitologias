package model.acciones.basicas;

import model.acciones.Accion;

// Esta accion representa una defensa en lugar de un ataque.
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
