package model.enemigos;

import model.acciones.Accion;
import model.estrategias.EstrategiaCombate;
import model.personaje.Personaje;

// Producto abstracto base para las familias de enemigos
public abstract class Enemigo extends Personaje {

    private final String panteon;
    private final String categoria;
    private final int puntosOtorgados;
    private EstrategiaCombate estrategia;

    protected Enemigo(String nombre, String panteon, String categoria, int vidaMax, int fuerza,
            int resistencia, int agilidad, int puntosOtorgados, EstrategiaCombate estrategia) {
        super(nombre, vidaMax, fuerza, resistencia, agilidad);
        this.panteon = panteon;
        this.categoria = categoria;
        this.puntosOtorgados = puntosOtorgados;
        this.estrategia = estrategia;
    }

    public String getPanteon() {
        return panteon;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getPuntosOtorgados() {
        return puntosOtorgados;
    }

    public EstrategiaCombate getEstrategia() {
        return estrategia;
    }

    public void setEstrategia(EstrategiaCombate estrategia) {
        this.estrategia = estrategia;
    }

    public Accion decidirAccion(Personaje rival) {
        return estrategia.decidirAccion(this, rival);
    }

    public String getPresentacion() {
        return getNombre() + " del " + panteon + " [" + categoria + "]";
    }
}
