package factories;

import model.enemigos.Bestia;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;

// Patron Abstract Factory - crea la familia de enemigos de un panteon
public interface FabricaPanteon {

    Guerrero crearGuerrero();

    Hechicero crearHechicero();

    Bestia crearBestia();

    String getNombrePanteon();
}
