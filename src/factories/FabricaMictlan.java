package factories;

import model.enemigos.Bestia;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;
import model.enemigos.concretos.mictlan.AguilaCaballero;
import model.enemigos.concretos.mictlan.Ahuizotl;
import model.enemigos.concretos.mictlan.Tlamatini;

// Esta fabrica crea la familia de enemigos de Mictlan.
public class FabricaMictlan implements FabricaPanteon {

    @Override
    public Guerrero crearGuerrero() {
        return new AguilaCaballero();
    }

    @Override
    public Hechicero crearHechicero() {
        return new Tlamatini();
    }

    @Override
    public Bestia crearBestia() {
        return new Ahuizotl();
    }

    @Override
    public String getNombrePanteon() {
        return "Mictlan";
    }
}
