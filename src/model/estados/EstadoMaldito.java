package model.estados;

import model.personaje.Personaje;

// Este estado quita vida automaticamente durante varios turnos.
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
        // La maldicion dura un numero limitado de turnos y luego desaparece.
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
