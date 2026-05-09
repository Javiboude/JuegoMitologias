package model.estados;

import model.personaje.Personaje;

// Patrón State - ConcreteState (estado normal del personaje)
public class EstadoActivo implements EstadoPersonaje {

    @Override
    public void recibirDaño(Personaje p, int cantidad) {
        p.restarVida(cantidad);
        // Si la vida baja del 30%, transición automática a EstadoHerido
        if (p.getVidaActual() < p.getVidaMax() * 0.3) {
            p.setEstado(new EstadoHerido());
            System.out.println(p.getNombre() + " está gravemente herido.");
        }
    }

    @Override
    public void efectoInicioTurno(Personaje p) {
        // Sin efectos en estado normal
    }

    @Override
    public boolean puedeAtacar() {
        return true;
    }

    @Override
    public String getNombre() {
        return "Activo";
    }
}
