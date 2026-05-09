package model.estados;

import model.personaje.Personaje;

// Patrón State - ConcreteState (petrificado: no puede atacar durante 2 turnos)
public class EstadoPetrificado implements EstadoPersonaje {

    private int turnosRestantes;

    public EstadoPetrificado() {
        this.turnosRestantes = 2;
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
        turnosRestantes--;
        System.out.println(p.getNombre() + " está petrificado. Turnos restantes: " + turnosRestantes);
        if (turnosRestantes <= 0) {
            p.setEstado(new EstadoActivo());
            System.out.println(p.getNombre() + " se ha liberado de la petrificación.");
        }
    }

    @Override
    public boolean puedeAtacar() {
        return false;
    }

    @Override
    public String getNombre() {
        return "Petrificado";
    }
}
