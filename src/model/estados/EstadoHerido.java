package model.estados;

import model.personaje.Personaje;

// Patrón State - ConcreteState (vida por debajo del 30%)
public class EstadoHerido implements EstadoPersonaje {

    @Override
    public void recibirDaño(Personaje p, int cantidad) {
        // Herido recibe un 50% más de daño
        int danoAmpliado = (int)(cantidad * 1.5);
        p.restarVida(danoAmpliado);
        // Si recupera vida por encima del 30%, vuelve a Activo
        if (p.getVidaActual() >= p.getVidaMax() * 0.3) {
            p.setEstado(new EstadoActivo());
        }
    }

    @Override
    public void efectoInicioTurno(Personaje p) {
        // Sin efectos adicionales, el daño extra ya está en recibirDaño
    }

    @Override
    public boolean puedeAtacar() {
        return true;
    }

    @Override
    public String getNombre() {
        return "Herido";
    }
}
