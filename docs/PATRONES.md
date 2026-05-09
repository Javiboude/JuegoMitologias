# Los 7 patrones del proyecto

Este documento es la **referencia teórica** que sirve también como base para la memoria del Día 11. Cada sección sigue la misma estructura: problema, analogía, estructura, código y aplicación al proyecto.

---

## ¿Qué es un patrón de diseño?

Un patrón es una **solución probada y reutilizable a un problema recurrente** en el diseño de software orientado a objetos. No es código que se copia, es una *idea estructural* que se adapta a cada caso.

En 1994, los **Gang of Four (GoF)** publicaron un libro recopilando 23 patrones que sigue siendo la referencia. Este proyecto usa 7 de ellos.

Los GoF clasifican los patrones en 3 familias:

- **Creacionales** → cómo se *crean* los objetos. (Singleton, Abstract Factory.)
- **Estructurales** → cómo se *componen* los objetos. (Decorator, Facade.)
- **De comportamiento** → cómo *interactúan*. (Strategy, State, Template Method.)

---

## 1 · Strategy (de comportamiento) · 1 punto

### Problema

Un objeto debe comportarse de varias maneras intercambiables sin que el código se llene de `if/else`.

### Analogía

Un viajero al aeropuerto puede ir en coche, taxi, metro o bici. El destino es el mismo, lo que cambia es el medio. Cada medio es una "estrategia".

### Estructura

- Interfaz `Strategy` con el método común.
- Varias clases `ConcreteStrategy` que la implementan.
- Una clase `Context` que tiene una referencia a una `Strategy` y delega en ella.

### Código aplicado al proyecto

```java
public interface EstrategiaCombate {
    Accion decidirAccion(Personaje yo, Personaje rival);
}

public class EstrategiaBelica implements EstrategiaCombate {
    public Accion decidirAccion(Personaje yo, Personaje rival) {
        return new AtaqueFisico();
    }
}

public class Enemigo {
    private EstrategiaCombate estrategia;
    public Accion jugarTurno(Personaje rival) {
        return estrategia.decidirAccion(this, rival);
    }
}
```

### Cómo se usa en este juego

Cada `Enemigo` tiene una `EstrategiaCombate` asignada al crearse desde su fábrica. Las estrategias disponibles son:

- `EstrategiaBelica` — atacar siempre al máximo. La usan los Guerreros.
- `EstrategiaHeretica` — alterna ataques mágicos y maldiciones. La usan los Hechiceros.
- `EstrategiaSalvaje` — depende del estado: ataca con vida alta, huye con vida baja. La usan las Bestias.

---

## 2 · Decorator (estructural) · 1 punto

### Problema

Añadir funcionalidades a un objeto sin modificar su clase ni crear una jerarquía explosiva de subclases.

### Analogía

Un café espresso al que se le añade leche, azúcar y canela. Cada añadido envuelve al anterior y le suma algo.

### Estructura

- Interfaz `Component` con la operación común.
- `ConcreteComponent`: la versión sin decorar.
- Clase abstracta `Decorator` que implementa `Component` y *contiene* otra `Component`.
- Varios `ConcreteDecorator` que añaden comportamiento antes o después de delegar.

### Código aplicado al proyecto

```java
public interface Accion {
    int getDano();
    String getDescripcion();
}

public class AtaqueFisico implements Accion {
    public int getDano() { return 10; }
    public String getDescripcion() { return "ataque físico"; }
}

public abstract class AccionDecorator implements Accion {
    protected Accion accionEnvuelta;
    public AccionDecorator(Accion a) { this.accionEnvuelta = a; }
}

public class BendecidoPorAtenea extends AccionDecorator {
    public BendecidoPorAtenea(Accion a) { super(a); }
    public int getDano() { return (int)(accionEnvuelta.getDano() * 1.5); }
    public String getDescripcion() {
        return accionEnvuelta.getDescripcion() + " bendecido por Atenea";
    }
}
```

Uso:

```java
Accion ataque = new BendecidoPorAtenea(new AtaqueFisico());
// Daño: 15. Descripción: "ataque físico bendecido por Atenea"
```

### Decoradores del juego

- `BendecidoPorAtenea` — +50% daño si Fuerza > 70.
- `BendecidoPorHermes` — añade efecto de esquiva.
- `MalditoPorHades` — drena vida del propio personaje cada turno.

---

## 3 · State (de comportamiento) · 1 punto

### Problema

Un objeto cambia de comportamiento según un estado interno y los `if (estado == ...)` se reparten por todo el código.

### Analogía

Un semáforo. En "Rojo" no deja pasar; al cabo de X segundos pasa a "Verde". Cada estado sabe qué hacer y a qué estado pasar.

### Estructura

- Una clase `Context` con una referencia al estado actual.
- Interfaz `State` con las acciones posibles.
- Varias clases `ConcreteState` que implementan el comportamiento de cada estado y deciden las transiciones.

### Diferencia con Strategy

El código de Strategy y State se parece. La diferencia es la intención: en Strategy el cliente *elige* la estrategia desde fuera; en State el estado *cambia solo* según los eventos internos.

### Código aplicado al proyecto

```java
public interface EstadoPersonaje {
    void recibirDano(Personaje p, int cantidad);
    boolean puedeAtacar();
    String getNombre();
}

public class EstadoActivo implements EstadoPersonaje {
    public void recibirDano(Personaje p, int cantidad) {
        p.restarVida(cantidad);
        if (p.getVidaActual() < p.getVidaMax() * 0.3)
            p.setEstado(new EstadoHerido());
    }
    public boolean puedeAtacar() { return true; }
    public String getNombre() { return "Activo"; }
}
```

### Estados del juego

`Activo`, `Herido`, `Maldito`, `Bendecido`, `Petrificado`.

---

## 4 · Abstract Factory (creacional) · 2 puntos

### Problema

Crear *familias* de objetos relacionados, donde cada familia es coherente y no se mezcla con otras.

### Analogía

Una fábrica de muebles con varios estilos: moderno, rústico, victoriano. Si pides "estilo rústico", recibes silla, mesa y lámpara rústicas. No mezclas piezas de estilos distintos.

### Estructura

- Interfaz `AbstractFactory` con métodos para crear cada tipo de producto.
- Varias `ConcreteFactory`, una por familia.
- Productos abstractos (`Guerrero`, `Hechicero`, `Bestia`).
- Productos concretos (`Hoplita`, `Berserker`, `Oraculo`...).

### Código aplicado al proyecto

```java
public interface FabricaPanteon {
    Guerrero crearGuerrero();
    Hechicero crearHechicero();
    Bestia crearBestia();
}

public class FabricaOlimpo implements FabricaPanteon {
    public Guerrero crearGuerrero()   { return new Hoplita(); }
    public Hechicero crearHechicero() { return new Oraculo(); }
    public Bestia crearBestia()       { return new Minotauro(); }
}
```

### Familias del juego

| Categoría | Olimpo | Asgard | Mictlán |
|---|---|---|---|
| **Guerrero** | Hoplita | Berserker | Águila Caballero |
| **Hechicero** | Oráculo | Völva | Tlamatini |
| **Bestia** | Minotauro | Fenrir | Ahuízotl |

---

## 5 · Singleton (creacional) · 1 punto

### Problema

Garantizar que solo exista **una instancia** de cierta clase y que cualquier parte del código acceda a ella.

### Analogía

El presidente del gobierno. Solo hay uno y todos acceden al mismo.

### Estructura

- Constructor privado.
- Atributo estático que guarda la única instancia.
- Método estático `getInstance()` que la devuelve, creándola si no existe.

### Código aplicado al proyecto

```java
public class CalculadorDano {
    private static CalculadorDano instancia;

    private CalculadorDano() { }

    public static CalculadorDano getInstance() {
        if (instancia == null) instancia = new CalculadorDano();
        return instancia;
    }

    public int calcularDano(Personaje atac, Personaje def, Accion accion) {
        int base = accion.getDano();
        int modFuerza = atac.getFuerza() / 10;
        int modResistencia = def.getResistencia() / 10;
        return Math.max(0, base + modFuerza - modResistencia);
    }
}
```

Uso desde cualquier parte:

```java
int dano = CalculadorDano.getInstance().calcularDano(atac, def, accion);
```

---

## 6 · Template Method (de comportamiento) · 1 punto

### Problema

Tienes un algoritmo cuyos pasos siempre son los mismos en orden, pero algunos varían según el tipo concreto. Quieres definir el esqueleto en una clase abstracta y dejar que las subclases rellenen los huecos.

### Analogía

Una receta de bizcocho: los pasos siempre son los mismos, lo que cambia entre bizcocho de chocolate y bizcocho de limón son los ingredientes concretos.

### Estructura

- Clase abstracta con un **método plantilla `final`** que define el orden.
- Varios métodos abstractos que las subclases deben implementar.
- (Opcional) Métodos *hook* con implementación por defecto que las subclases pueden sobrescribir.

### Código aplicado al proyecto

```java
public abstract class Enemigo {
    protected EstrategiaCombate estrategia;

    public final Accion decidirSiguienteAccion(Personaje rival) {
        observarRival(rival);
        Accion candidata = elegirAccionBase();
        Accion ajustada = ajustarPorEstrategia(candidata, rival);
        return decorarSegunAtributos(ajustada);
    }

    protected void observarRival(Personaje rival) {
        System.out.println(getNombre() + " observa al rival...");
    }

    protected abstract Accion elegirAccionBase();

    protected Accion ajustarPorEstrategia(Accion a, Personaje rival) {
        return estrategia.decidirAccion(this, rival);
    }

    protected Accion decorarSegunAtributos(Accion a) {
        return a;  // hook: las subclases pueden personalizarlo
    }

    public abstract String getNombre();
}
```

Subclase concreta:

```java
public class Hoplita extends Guerrero {
    protected Accion elegirAccionBase() {
        return new AtaqueFisico();
    }
    public String getNombre() { return "Hoplita"; }
}
```

---

## 7 · Facade (estructural) · 1 punto

### Problema

El sistema tiene muchas clases internas y la lógica para usarlas es compleja. Se quiere ofrecer al cliente una interfaz simple que oculte esa complejidad.

### Analogía

Una agencia de viajes. Por dentro se coordinan vuelos, hoteles y taxis. El cliente solo dice "quiero ir a Roma una semana".

### Estructura

- Un subsistema con varias clases.
- Una clase `Facade` que expone métodos simples y por dentro coordina el subsistema.

### Código aplicado al proyecto

```java
public class GameController {
    private Kairos jugador;
    private FabricaPanteon fabrica;
    private Combate combateActual;
    private List<FabricaPanteon> panteones;
    private int indicePanteon;

    public void iniciarPartida(int fuerza, int resistencia, int agilidad) {
        jugador = new Kairos(fuerza, resistencia, agilidad);
        panteones = List.of(new FabricaOlimpo(), new FabricaAsgard(), new FabricaMictlan());
        indicePanteon = 0;
        fabrica = panteones.get(0);
    }

    public void siguienteCombate() {
        Enemigo enemigo = generarEnemigoAleatorio();
        combateActual = new Combate(jugador, enemigo);
        combateActual.iniciar();
    }

    public boolean jugadorSigueVivo() { return jugador.estaVivo(); }
    public int getPuntuacion()        { return jugador.getPuntos(); }

    private Enemigo generarEnemigoAleatorio() { /* ... */ }
}
```

El `Main` se vuelve trivial:

```java
public class Main {
    public static void main(String[] args) {
        GameController game = new GameController();
        game.iniciarPartida(70, 60, 65);
        while (game.jugadorSigueVivo()) {
            game.siguienteCombate();
        }
        System.out.println("Puntuación final: " + game.getPuntuacion());
    }
}
```

---

## Cómo encajan los 7 patrones juntos

```
Main
  │
  ▼
GameController  ◄── Facade
  │
  ├──► Kairos (Personaje)
  │      └── tiene EstadoPersonaje  ◄── State
  │
  ├──► FabricaPanteon  ◄── Abstract Factory
  │      └── crea Enemigos  ◄── Template Method
  │            └── tiene EstrategiaCombate  ◄── Strategy
  │
  └──► Combate
         └── usa CalculadorDano.getInstance()  ◄── Singleton
                  └── recibe Acciones decoradas  ◄── Decorator
```
