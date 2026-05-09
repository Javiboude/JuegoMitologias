package model.enemigos;

import model.acciones.Accion;
import model.acciones.decoradores.BendecidoPorAtenea;
import model.acciones.decoradores.BendecidoPorHermes;
import model.estrategias.EstrategiaCombate;
import model.personaje.Personaje;

// Producto abstracto base para las familias de enemigos
public abstract class Enemigo extends Personaje {

	private final String panteon;
	private final String categoria;
	private final int puntosOtorgados;
	private EstrategiaCombate estrategia;

	protected Enemigo(String nombre, String panteon, String categoria, int vidaMax, int fuerza, int resistencia,
			int agilidad, int puntosOtorgados, EstrategiaCombate estrategia) {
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

	// Template Method: define el esqueleto para decidir la siguiente accion.
	public final Accion decidirSiguienteAccion(Personaje rival) {
		observarRival(rival);
		Accion accionBase = elegirAccionBase();
		Accion accionAjustada = ajustarPorEstrategia(accionBase, rival);
		return decorarSegunAtributos(accionAjustada);
	}

	protected void observarRival(Personaje rival) {
		System.out.println(getNombre() + " observa a " + rival.getNombre() + " antes de actuar.");
	}

	protected abstract Accion elegirAccionBase();

	protected Accion ajustarPorEstrategia(Accion accionBase, Personaje rival) {
		return estrategia.decidirAccion(this, rival);
	}

	protected Accion decorarSegunAtributos(Accion accion) {
		Accion accionDecorada = accion;

		if (getFuerza() > 70) {
			accionDecorada = new BendecidoPorAtenea(accionDecorada, getFuerza());
		}
		if (getAgilidad() > 60) {
			accionDecorada = new BendecidoPorHermes(accionDecorada, getAgilidad());
		}

		return accionDecorada;
	}

	public Accion decidirAccion(Personaje rival) {
		return decidirSiguienteAccion(rival);
	}

	public String getPresentacion() {
		return getNombre() + " del " + panteon + " [" + categoria + "]";
	}
}
