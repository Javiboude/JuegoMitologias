package model.personaje;

// Kairos es el protagonista controlado por el jugador.
// Hereda lo comun de Personaje y anade la puntuacion.
public class Kairos extends Personaje {
    
	private int puntos;

    public Kairos(int fuerza, int resistencia, int agilidad) {
        super("Kairos", 100, fuerza, resistencia, agilidad);
        this.puntos = 0;
    }

    public int getPuntos() {
        return puntos;
    }

    public void sumarPuntos(int p) {
        this.puntos += p;
    }
}
