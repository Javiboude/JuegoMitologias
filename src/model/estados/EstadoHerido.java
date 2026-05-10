package model.estados;

import model.personaje.Personaje;

// Este estado representa a un personaje muy debilitado.
public class EstadoHerido implements EstadoPersonaje {

    @Override
    public void recibirDaño(Personaje p, int cantidad) {
        // Estando herido, cualquier golpe le afecta bastante mas.
        int danoAmpliado = (int)(cantidad * 1.5);
        p.restarVida(danoAmpliado);
        // Si logra recuperarse por encima del umbral, vuelve al estado normal.
        if (p.getVidaActual() >= p.getVidaMax() * 0.3) {
            p.setEstado(new EstadoActivo());
        }
    }

    @Override
    public void efectoInicioTurno(Personaje p) {
        // Aqui no hago nada porque el efecto del estado ya esta en recibir dano.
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
