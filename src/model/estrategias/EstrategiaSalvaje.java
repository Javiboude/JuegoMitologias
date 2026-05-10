package model.estrategias;

import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.acciones.basicas.Defender;
import model.acciones.basicas.UsarPocion;
import model.personaje.Personaje;

// Esta estrategia cambia segun la vida que le quede a la bestia.
public class EstrategiaSalvaje implements EstrategiaCombate {

    @Override
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        double vidaPorcentaje = (double) yo.getVidaActual() / yo.getVidaMax();

        if (vidaPorcentaje < 0.3) {
            // Si esta a punto de caer, intenta ganar tiempo curandose.
            return new UsarPocion();
        } else if (vidaPorcentaje < 0.5) {
            // En una situacion intermedia prioriza aguantar el siguiente golpe.
            return new Defender();
        } else {
            // Si va sobrado de vida, se comporta de forma agresiva.
            return new AtaqueFisico();
        }
    }
}
