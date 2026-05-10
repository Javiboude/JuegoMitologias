package model.estados;

import model.personaje.Personaje;

// Este es el estado normal del personaje, sin efectos especiales.
public class EstadoActivo implements EstadoPersonaje {

    @Override
    public void recibirDaño(Personaje p, int cantidad) {
        p.restarVida(cantidad);
        // Si la vida cae demasiado, el personaje pasa al estado herido.
        if (p.getVidaActual() < p.getVidaMax() * 0.3) {
            p.setEstado(new EstadoHerido());
            System.out.println(p.getNombre() + " está gravemente herido.");
        }
    }

    @Override
    public void efectoInicioTurno(Personaje p) {
        // En este estado no hay efectos automaticos al empezar el turno.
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
