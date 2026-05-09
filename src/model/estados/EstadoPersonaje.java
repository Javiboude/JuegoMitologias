package model.estados;

import model.personaje.Personaje;

// Patrón State - interfaz State
public interface EstadoPersonaje {

    // Gestiona el daño recibido y las transiciones de estado
    void recibirDaño(Personaje p, int cantidad);

    // Efecto que se aplica al inicio de cada turno (veneno, bendición, etc.)
    void efectoInicioTurno(Personaje p);

    // Indica si el personaje puede atacar en este estado
    boolean puedeAtacar();

    // Nombre del estado para mostrarlo por consola
    String getNombre();
}
