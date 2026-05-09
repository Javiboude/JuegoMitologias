package model.estrategias;

import model.acciones.Accion;
import model.personaje.Personaje;

// Patrón Strategy - interfaz Strategy
public interface EstrategiaCombate {
    Accion decidirAccion(Personaje yo, Personaje rival);
}
