# Concepto del juego y arquitectura

## Concepto narrativo

Eres **Kairos**, un mortal elegido por los dioses del Olimpo para convertirte en su campeón. Para ganar la inmortalidad, debes recorrer los **tres panteones** y derrotar a los campeones de cada uno. Si caes, mueres mortal. Si vences, te conviertes en deidad.

## Los tres panteones (worlds)

Los combates se desarrollan en tres mundos en orden de dificultad creciente:

| Orden | Panteón | Estética | Dificultad |
|---|---|---|---|
| 1 | **Olimpo** (Grecia) | Templos blancos, dorados, mar Egeo | Inicial |
| 2 | **Asgard** (Nórdica) | Frío, runas, hidromiel | Media |
| 3 | **Mictlán** (Azteca) | Sangre, jaguares, obsidiana | Final |

## Las tres categorías de enemigo

Los arquetipos universales que aparecen adaptados en cada panteón. Esto **es** el patrón Abstract Factory en acción:

| Categoría | Olimpo | Asgard | Mictlán |
|---|---|---|---|
| **Guerrero** | Hoplita | Berserker | Águila Caballero |
| **Hechicero** | Oráculo de Delfos | Völva | Tlamatini |
| **Bestia** | Minotauro | Fenrir | Ahuízotl |

Total: **9 enemigos concretos**.

## Atributos del personaje

Tanto Kairos como los enemigos tienen los mismos atributos numéricos:

- **Vida** (vidaMax y vidaActual) — cuánto daño aguanta antes de morir.
- **Fuerza** — afecta al daño de los ataques físicos.
- **Resistencia** — reduce el daño recibido.
- **Agilidad** — afecta a probabilidad de esquiva e iniciativa.

Al iniciar la partida, el jugador define los valores de Kairos.

## Acciones disponibles

### Acciones base (Día 1 y Día 2)

- `AtaqueFisico` — daño base de tipo físico.
- `AtaqueMagico` — daño base de tipo mágico.
- `Defender` — reduce el daño recibido este turno.
- `UsarPocion` — restaura vida o cura un estado negativo.

### Decoradores (Día 3)

Modifican una acción base sin cambiar su tipo:

- `BendecidoPorAtenea` — +50% daño si Fuerza > 70.
- `BendecidoPorHermes` — añade probabilidad de esquiva.
- `MalditoPorHades` — drena 5 de vida del propio personaje cada turno.

Ejemplo de combinación: `new BendecidoPorAtenea(new AtaqueFisico())`.

## Estados del personaje

Implementados con el patrón State (Día 4):

- **Activo** — estado normal, recibe y hace daño con normalidad.
- **Herido** — vida < 30%, recibe +50% de daño.
- **Maldito** — pierde 5 de vida por turno (lo aplican los Hechiceros).
- **Bendecido** — recupera 3 de vida por turno (lo da una poción).
- **Petrificado** — equivalente a paralizado, no puede atacar 2 turnos (lo provoca, por ejemplo, el ataque de un Oráculo).

## Estrategias del enemigo

Implementadas con el patrón Strategy (Día 5):

- **Belica** — siempre ataca al máximo. La usan los Guerreros.
- **Heretica** — alterna ataques mágicos y maldiciones. La usan los Hechiceros.
- **Salvaje** — ataca si tiene vida alta, huye o se cura si está herido. La usan las Bestias.

## Dinámica del combate

1. Al inicio de cada combate se sortea quién ataca primero.
2. Por turnos, el jugador elige acción y el enemigo decide la suya según su estrategia (Strategy + Template Method).
3. La acción se decora si los atributos del personaje lo justifican (Decorator).
4. El `CalculadorDano` (Singleton) calcula el daño aplicando la fórmula.
5. Quien recibe daño puede cambiar de estado (State).
6. El combate termina cuando alguien se queda sin vida.
7. Si gana Kairos, suma puntos y pasa al siguiente combate.
8. Si pierde Kairos, fin de la partida y se muestra la puntuación final.

---

## Arquitectura: paquetes

```
src/
├── main/                          → Main, punto de entrada
├── controller/
│   └── GameController.java        → Facade del subsistema completo
├── model/
│   ├── personaje/
│   │   ├── Personaje.java         → clase base
│   │   └── Kairos.java            → protagonista
│   ├── enemigos/
│   │   ├── Enemigo.java           → abstracta · Template Method
│   │   ├── Guerrero.java          → categoría
│   │   ├── Hechicero.java         → categoría
│   │   ├── Bestia.java            → categoría
│   │   └── concretos/
│   │       ├── olimpo/            → Hoplita, Oraculo, Minotauro
│   │       ├── asgard/            → Berserker, Volva, Fenrir
│   │       └── mictlan/           → AguilaCaballero, Tlamatini, Ahuizotl
│   ├── acciones/
│   │   ├── Accion.java            → interfaz
│   │   ├── basicas/               → AtaqueFisico, AtaqueMagico, Defender, UsarPocion
│   │   └── decoradores/           → AccionDecorator, BendecidoPorAtenea, ...
│   ├── estrategias/
│   │   ├── EstrategiaCombate.java → interfaz · Strategy
│   │   ├── EstrategiaBelica.java
│   │   ├── EstrategiaHeretica.java
│   │   └── EstrategiaSalvaje.java
│   └── estados/
│       ├── EstadoPersonaje.java   → interfaz · State
│       ├── EstadoActivo.java
│       ├── EstadoHerido.java
│       ├── EstadoMaldito.java
│       ├── EstadoBendecido.java
│       └── EstadoPetrificado.java
├── factories/
│   ├── FabricaPanteon.java        → interfaz · Abstract Factory
│   ├── FabricaOlimpo.java
│   ├── FabricaAsgard.java
│   └── FabricaMictlan.java
├── combate/
│   ├── Combate.java               → orquesta los turnos
│   └── CalculadorDano.java        → Singleton
└── util/
    ├── ConsolaUI.java             → colores ANSI, barras de vida
    └── Narrativa.java             → textos entre combates
```

## Mapa de dependencias entre patrones

```
GameController (Facade)
    │
    ├── crea ─► Kairos (Personaje)
    │             └── tiene ─► EstadoPersonaje (State)
    │
    ├── usa  ─► FabricaPanteon (Abstract Factory)
    │             └── crea ─► Enemigo (Template Method)
    │                           └── tiene ─► EstrategiaCombate (Strategy)
    │
    └── usa  ─► Combate
                  ├── pide cálculo ─► CalculadorDano (Singleton)
                  └── trabaja con ─► Accion (Decorator)
```

## Decisiones de diseño que conviene defender en la presentación

1. **Por qué Abstract Factory y no Factory Method.** Cada panteón es una *familia coherente* de tres tipos (Guerrero + Hechicero + Bestia). Factory Method crearía un solo tipo. Abstract Factory garantiza que mezclar piezas de panteones distintos no sea posible.
2. **Por qué Template Method y no Strategy en `Enemigo`.** El algoritmo de "decidir siguiente acción" tiene un esqueleto fijo (observar → elegir base → ajustar → decorar). Strategy se usa *dentro* de un paso de ese esqueleto. Son patrones complementarios.
3. **Por qué Decorator y no herencia para las acciones.** Si fuera herencia, necesitaría una clase por cada combinación posible (`AtaquePoderosoCriticoConEspada`). Con Decorator se compone en tiempo de ejecución y se evita la explosión combinatoria.
4. **Por qué Singleton para CalculadorDano y no método estático.** Un Singleton permite mantener estado interno (por ejemplo, un log de daños hechos en la partida) y reemplazar la implementación en pruebas.
5. **Por qué Facade en GameController.** El `Main` no debe conocer la complejidad interna del juego. Si mañana se cambia la lógica de combate, el `Main` no se entera.
