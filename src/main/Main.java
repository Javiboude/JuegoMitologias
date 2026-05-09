package main;

import combate.CalculadorDaño;
import factories.FabricaAsgard;
import factories.FabricaMictlan;
import factories.FabricaOlimpo;
import factories.FabricaPanteon;
import model.acciones.Accion;
import model.acciones.basicas.AtaqueFisico;
import model.acciones.basicas.AtaqueMagico;
import model.acciones.decoradores.BendecidoPorAtenea;
import model.acciones.decoradores.BendecidoPorHermes;
import model.acciones.decoradores.MalditoPorHades;
import model.enemigos.Bestia;
import model.enemigos.Enemigo;
import model.enemigos.Guerrero;
import model.enemigos.Hechicero;
import model.estados.EstadoBendecido;
import model.estados.EstadoMaldito;
import model.estados.EstadoPetrificado;
import model.estrategias.EstrategiaBelica;
import model.estrategias.EstrategiaHeretica;
import model.estrategias.EstrategiaSalvaje;
import model.personaje.Kairos;
import model.personaje.Personaje;

/**
 * Punto de entrada del juego.
 *
 * Dia 1: prueba del esqueleto basico.
 * Dia 2: prueba del Singleton CalculadorDano.
 *
 * En el Dia 9 se reescribira para delegar todo el arranque del juego
 * en GameController (patron Facade).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== BATALLA DE MITOLOGIAS ===");
        System.out.println();

        // Dia 1: esqueleto
        Kairos kairos = new Kairos(70, 60, 65);
        System.out.println("Heroe creado: " + kairos);

        Accion accion = new AtaqueFisico();
        System.out.println("Accion disponible: " + accion.getDescripcion()
                + " (daño base " + accion.getDaño() + ")");

        kairos.recibirDaño(15);
        System.out.println("Tras recibir 15 de dano: " + kairos);
        System.out.println();

        // Dia 2: Singleton CalculadorDano
        Personaje rival = new Personaje("Hoplita", 80, 55, 40, 50);
        System.out.println("Rival simulado: " + rival);
        System.out.println();

        CalculadorDaño calc1 = CalculadorDaño.getInstance();
        CalculadorDaño calc2 = CalculadorDaño.getInstance();
        System.out.println("¿Misma instancia? " + (calc1 == calc2));

        Accion fisico = new AtaqueFisico();
        int danoFisico = calc1.calcularDaño(kairos, rival, fisico);
        rival.recibirDaño(danoFisico);
        System.out.println("Kairos usa " + fisico.getDescripcion()
                + " -> " + danoFisico + " de dano  |  " + rival);

        Accion magico = new AtaqueMagico();
        int danoMagico = calc1.calcularDaño(kairos, rival, magico);
        rival.recibirDaño(danoMagico);
        System.out.println("Kairos usa " + magico.getDescripcion()
                + " -> " + danoMagico + " de dano  |  " + rival);

        System.out.println();
        System.out.println("Dano total infligido en la partida: "
                + calc1.getTotalDanoInfligido());

        // Dia 3: Decorator
        System.out.println("--- DIA 3: DECORATOR ---");
        System.out.println();

        Accion atenea = new BendecidoPorAtenea(new AtaqueFisico(), kairos.getFuerza());
        System.out.println(atenea.getDescripcion() + " -> daño: " + atenea.getDaño());

        Accion atenea2 = new BendecidoPorAtenea(new AtaqueFisico(), 80);
        System.out.println(atenea2.getDescripcion() + " -> daño: " + atenea2.getDaño());

        Accion hermes = new BendecidoPorHermes(new AtaqueFisico(), kairos.getAgilidad());
        System.out.println(hermes.getDescripcion() + " -> daño: " + hermes.getDaño());

        Accion hades = new MalditoPorHades(new AtaqueFisico());
        System.out.println(hades.getDescripcion() + " -> daño: " + hades.getDaño());

        Accion combinado = new BendecidoPorHermes(
                new BendecidoPorAtenea(new AtaqueFisico(), 80), 65);
        System.out.println(combinado.getDescripcion() + " -> daño: " + combinado.getDaño());

        // Dia 4: State
        System.out.println();
        System.out.println("--- DIA 4: STATE ---");
        Personaje heroe = new Personaje("Heroe", 100, 70, 60, 65);
        System.out.println("Estado inicial: " + heroe);

        heroe.setEstado(new EstadoMaldito());
        heroe.efectoInicioTurno();
        heroe.efectoInicioTurno();
        System.out.println("Tras 2 turnos maldito: " + heroe);

        heroe.setEstado(new EstadoBendecido());
        heroe.efectoInicioTurno();
        System.out.println("Tras 1 turno bendecido: " + heroe);

        heroe.setEstado(new EstadoPetrificado());
        System.out.println("¿Puede atacar petrificado? " + heroe.puedeAtacar());
        heroe.efectoInicioTurno();
        heroe.efectoInicioTurno();
        System.out.println("¿Puede atacar tras 2 turnos? " + heroe.puedeAtacar());

        // Dia 5: Strategy
        System.out.println();
        System.out.println("--- DIA 5: STRATEGY ---");
        Personaje guerrero = new Personaje("Hoplita", 80, 55, 40, 50);
        Personaje hechicero = new Personaje("Oraculo", 60, 30, 30, 70);
        Personaje bestia = new Personaje("Minotauro", 90, 65, 50, 40);

        System.out.println("Guerrero elige: "
                + new EstrategiaBelica().decidirAccion(guerrero, heroe).getDescripcion());
        System.out.println("Hechicero elige: "
                + new EstrategiaHeretica().decidirAccion(hechicero, heroe).getDescripcion());
        System.out.println("Bestia (vida alta) elige: "
                + new EstrategiaSalvaje().decidirAccion(bestia, heroe).getDescripcion());
        bestia.restarVida(75);
        System.out.println("Bestia (vida baja) elige: "
                + new EstrategiaSalvaje().decidirAccion(bestia, heroe).getDescripcion());

        // Dia 6: Template Method
        System.out.println();
        System.out.println("--- DIA 6: TEMPLATE METHOD ---");
        Enemigo enemigoTemplate = new FabricaOlimpo().crearHechicero();
        Accion accionEnemigo = enemigoTemplate.decidirSiguienteAccion(heroe);
        System.out.println("Accion decidida por " + enemigoTemplate.getNombre() + ": "
                + accionEnemigo.getDescripcion() + " -> dano base " + accionEnemigo.getDaño());

        // Dia 8: Abstract Factory
        System.out.println();
        System.out.println("--- DIA 8: ABSTRACT FACTORY ---");
        mostrarFamilia(new FabricaOlimpo());
        mostrarFamilia(new FabricaAsgard());
        mostrarFamilia(new FabricaMictlan());
    }

    private static void mostrarFamilia(FabricaPanteon fabrica) {
        Guerrero guerrero = fabrica.crearGuerrero();
        Hechicero hechicero = fabrica.crearHechicero();
        Bestia bestia = fabrica.crearBestia();

        System.out.println("Panteon: " + fabrica.getNombrePanteon());
        System.out.println("  Guerrero  -> " + guerrero.getPresentacion() + " | estrategia: "
                + guerrero.getEstrategia().getClass().getSimpleName());
        System.out.println("  Hechicero -> " + hechicero.getPresentacion() + " | estrategia: "
                + hechicero.getEstrategia().getClass().getSimpleName());
        System.out.println("  Bestia    -> " + bestia.getPresentacion() + " | estrategia: "
                + bestia.getEstrategia().getClass().getSimpleName());
    }
}
