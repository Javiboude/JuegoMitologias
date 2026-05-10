package model.estados;

import model.personaje.Personaje;

// Este estado cura un poco de vida al inicio de cada turno.
public class EstadoBendecido implements EstadoPersonaje {

    private static final int CURACION_POR_TURNO = 3;
    private int turnosRestantes;

    public EstadoBendecido() {
        this.turnosRestantes = 3;
    }

    @Override
    public void recibirDaño(Personaje p, int cantidad) {
        p.restarVida(cantidad);
        if (p.getVidaActual() < p.getVidaMax() * 0.3) {
            p.setEstado(new EstadoHerido());
            System.out.println(p.getNombre() + " está gravemente herido.");
        }
    }

    @Override
    public void efectoInicioTurno(Personaje p) {
        p.sumarVida(CURACION_POR_TURNO);
        System.out.println(p.getNombre() + " recupera " + CURACION_POR_TURNO + " de vida por la bendición.");
        turnosRestantes--;
        // La bendicion tambien dura pocos turnos para que no sea permanente.
        if (turnosRestantes <= 0) {
            p.setEstado(new EstadoActivo());
            System.out.println("La bendición de " + p.getNombre() + " ha terminado.");
        }
    }

    @Override
    public boolean puedeAtacar() {
        return true;
    }

    @Override
    public String getNombre() {
        return "Bendecido";
    }
}
