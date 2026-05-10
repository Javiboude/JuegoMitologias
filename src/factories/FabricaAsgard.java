package factories;

import model.enemigos.Bestia;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;
import model.enemigos.concretos.asgard.Berserker;
import model.enemigos.concretos.asgard.Fenrir;
import model.enemigos.concretos.asgard.Volva;

// Esta fabrica crea la familia de enemigos de Asgard.
public class FabricaAsgard implements FabricaPanteon {

    @Override
    public Guerrero crearGuerrero() {
        return new Berserker();
    }

    @Override
    public Hechicero crearHechicero() {
        return new Volva();
    }

    @Override
    public Bestia crearBestia() {
        return new Fenrir();
    }

    @Override
    public String getNombrePanteon() {
        return "Asgard";
    }
}
