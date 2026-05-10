package model.estados;

import model.personaje.Personaje;

// Esta interfaz representa cualquier estado en el que pueda estar un personaje.
public interface EstadoPersonaje {

    // No solo recibe el dano: aqui tambien pueden producirse cambios de estado.
    void recibirDaño(Personaje p, int cantidad);

    // Esto me permite aplicar efectos automaticos por turno.
    void efectoInicioTurno(Personaje p);

    // Algunos estados impiden atacar, asi que lo consulto desde aqui.
    boolean puedeAtacar();

    // Lo uso para mostrar por consola en que situacion esta el personaje.
    String getNombre();
}
