package model.personaje;

import model.estados.EstadoActivo;
import model.estados.EstadoPersonaje;

// Esta es la clase base de cualquier personaje del juego.
// Aqui concentro los atributos comunes y la relacion con el patron State.
public class Personaje {

    protected String nombre;
    protected int vidaMax;
    protected int vidaActual;
    protected int fuerza;
    protected int resistencia;
    protected int agilidad;

    // Parte del comportamiento depende del estado actual para evitar llenar esta clase de ifs.
    private EstadoPersonaje estado;

    public Personaje(String nombre, int vidaMax, int fuerza, int resistencia, int agilidad) {
        this.nombre = nombre;
        this.vidaMax = vidaMax;
        this.vidaActual = vidaMax;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
        this.agilidad = agilidad;
        this.estado = new EstadoActivo();
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMax() {
        return vidaMax;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getResistencia() {
        return resistencia;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public EstadoPersonaje getEstado() {
        return estado;
    }

    public void setEstado(EstadoPersonaje nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void recibirDaño(int cantidad) {
        estado.recibirDaño(this, cantidad);
    }

    public void efectoInicioTurno() {
        estado.efectoInicioTurno(this);
    }

    public boolean puedeAtacar() {
        return estado.puedeAtacar();
    }

    public void restarVida(int cantidad) {
        vidaActual = Math.max(0, vidaActual - cantidad);
    }

    public void sumarVida(int cantidad) {
        vidaActual = Math.min(vidaMax, vidaActual + cantidad);
    }

    public void curar(int cantidad) {
        sumarVida(cantidad);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    @Override
    public String toString() {
        return nombre + " [Vida: " + vidaActual + "/" + vidaMax + "] [" + estado.getNombre() + "]";
    }
}
