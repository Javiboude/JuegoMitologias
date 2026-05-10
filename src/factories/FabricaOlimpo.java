package factories;

import model.enemigos.Bestia;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;
import model.enemigos.concretos.olimpo.Hoplita;
import model.enemigos.concretos.olimpo.Minotauro;
import model.enemigos.concretos.olimpo.Oraculo;

// Esta fabrica crea la familia de enemigos del Olimpo.
public class FabricaOlimpo implements FabricaPanteon {

    @Override
    public Guerrero crearGuerrero() {
        return new Hoplita();
    }

    @Override
    public Hechicero crearHechicero() {
        return new Oraculo();
    }

    @Override
    public Bestia crearBestia() {
        return new Minotauro();
    }

    @Override
    public String getNombrePanteon() {
        return "Olimpo";
    }
}
