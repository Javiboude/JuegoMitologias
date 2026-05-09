package combate;

import model.acciones.Accion;
import model.personaje.Personaje;

import java.util.Random;

public class CalculadorDaño {

	private static CalculadorDaño instancia;

	private CalculadorDaño() {
		this.rng = new Random();
		this.totalDañoInfligido = 0;
	}

	public static CalculadorDaño getInstance() {
		if (instancia == null) {
			instancia = new CalculadorDaño();
		}
		return instancia;
	}

	private final Random rng;
	private int totalDañoInfligido;

	public int calcularDaño(Personaje atacante, Personaje defensor, Accion accion) {
		int base = accion.getDaño();
		int bonusFuerza = atacante.getFuerza() / 10;
		int reduccion = defensor.getResistencia() / 10;
		int variacion = rng.nextInt(5) - 2;

		int dañoFinal = Math.max(1, base + bonusFuerza - reduccion + variacion);

		totalDañoInfligido += dañoFinal;
		return dañoFinal;
	}

	public int getTotalDanoInfligido() {
		return totalDañoInfligido;
	}

	public void reiniciar() {
		totalDañoInfligido = 0;
	}
}
