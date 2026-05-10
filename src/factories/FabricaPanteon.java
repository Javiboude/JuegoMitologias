package factories;

import model.enemigos.Bestia;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;

// Esta interfaz representa la fabrica abstracta de cada panteon.
// Gracias a esto puedo crear familias coherentes de enemigos sin mezclar mundos.
public interface FabricaPanteon {

    Guerrero crearGuerrero();

    Hechicero crearHechicero();

    Bestia crearBestia();

    String getNombrePanteon();
}
