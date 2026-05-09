package model.estados;

import model.personaje.Personaje;

// Patrón State - ConcreteState (maldición: pierde vida cada turno)
public class EstadoMaldito implements EstadoPersonaje {

    private static final int DANO_POR_TURNO = 5;
    private int turnosRestantes;

    public EstadoMaldito() {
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
        p.restarVida(DANO_POR_TURNO);
        System.out.println(p.getNombre() + " sufre " + DANO_POR_TURNO + " de daño por la maldición.");
        turnosRestantes--;
        if (turnosRestantes <= 0) {
            p.setEstado(new EstadoActivo());
            System.out.println("La maldición de " + p.getNombre() + " se ha disipado.");
        }
    }

    @Override
    public boolean puedeAtacar() {
        return true;
    }

    @Override
    public String getNombre() {
        return "Maldito";
    }
}
