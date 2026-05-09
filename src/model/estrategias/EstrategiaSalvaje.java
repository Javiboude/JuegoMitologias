package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.acciones.basicas.Defender;
import model.acciones.basicas.UsarPocion;
import model.personaje.Personaje;

// Patrón Strategy - ConcreteStrategy (usada por Bestias: decide según su vida actual)
public class EstrategiaSalvaje implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        double vidaPorcentaje = (double) yo.getVidaActual() / yo.getVidaMax();

        if (vidaPorcentaje < 0.3) {
            // Con poca vida, intenta curarse
            return new UsarPocion();
        } else if (vidaPorcentaje < 0.5) {
            // Con vida media, se defiende
            return new Defender();
        } else {
            // Con vida alta, ataca
            return new AtaqueFisico();
        }
    }
}
