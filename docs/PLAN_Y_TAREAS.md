# Plan de 12 días, tareas y modo de trabajo

## Objetivos del proyecto

Implementar un juego de combate por turnos en Java por consola que cumpla los 9 apartados del enunciado de Diseño de Software:

| Apartado | Patrón / Tarea | Puntos |
|---|---|---|
| 1 | Strategy (estrategias del enemigo) | 1 |
| 2 | Decorator (acciones modificadas) | 1 |
| 3 | State (estados del personaje) | 1 |
| 4 | Abstract Factory (creación de enemigos por mundo) | **2** |
| 5 | Singleton (calculador de daño) | 1 |
| 6 | Template Method (algoritmo de decisión del enemigo) | 1 |
| 7 | Facade (GameController) | 1 |
| 8 | Memoria (descripción + manual + diagramas) | 1 |
| 9 | Estilo, comentarios, indentación | 1 |

**Total: 10 puntos.** El proyecto cuenta el 25% de la nota final.

### Reglas críticas del enunciado

- Cada apartado se evalúa "todo o nada". Mejor 5 patrones perfectos que 7 a medias.
- Si el proyecto no compila, son 0 puntos en todo.
- El apartado 9 (estilo) solo cuenta si al menos otro está bien.

---

## Modo de trabajo

**Disponibilidad real:** 2 horas máximo al día.
**Total de horas para el proyecto:** ~22 horas en 12 días.
**Filosofía:** incremental. Cada día el proyecto debe seguir compilando.

### Cómo trabajamos cada día

1. Al empezar el día, revisar la tarea correspondiente en este documento.
2. Implementar las clases del día en Eclipse.
3. Ejecutar `Main.java` para verificar que sigue funcionando.
4. Si algo no compila, no pasar al día siguiente. Resolver primero.
5. Al terminar, marcar la tarea como completada y leer la del día siguiente.

### Decisiones de alcance ya tomadas

- **3 panteones** en lugar de 4 (Olimpo, Asgard, Mictlán). Suficiente para el Abstract Factory y ahorra ~2h.
- **Narrativa al mínimo**: dos líneas al entrar a cada panteón y un mensaje final con la puntuación.
- **El Día 10 es comodín**: si vas retrasado lo recuperas; si no, mete polish (colores ANSI, barras de vida).

---

## Plan día a día

### Día 1 · Esqueleto del proyecto ✅

Crear el proyecto Java en Eclipse. Crear paquetes base. Implementar las clases mínimas: `Personaje`, `Kairos`, interfaz `Accion`, `AtaqueFisico` y un `Main` de prueba. Verificar que compila y ejecuta.

**Archivos creados:**
- `src/model/personaje/Personaje.java`
- `src/model/personaje/Kairos.java`
- `src/model/acciones/Accion.java`
- `src/model/acciones/basicas/AtaqueFisico.java`
- `src/main/Main.java`

---

### Día 2 · Singleton (CalculadorDano)

Implementar la clase `CalculadorDano` como Singleton. Constructor privado, atributo estático `instancia`, método `getInstance()`. Implementar `calcularDano(atacante, defensor, accion)` con una fórmula sencilla basada en daño base, fuerza del atacante, resistencia del defensor y un factor aleatorio. Probarlo desde `Main`.

**Apartado 5 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/combate/CalculadorDano.java`

---

### Día 3 · Decorator (acciones decoradas)

Crear la clase abstracta `AccionDecorator` que implemente `Accion` y envuelva otra `Accion`. Crear al menos 3 decoradores concretos:

- `BendecidoPorAtenea` — +50% daño si Fuerza > 70.
- `BendecidoPorHermes` — añade probabilidad de esquiva en la descripción.
- `MalditoPorHades` — drena vida del propio personaje cada turno.

Demostrar combinación de decoradores en `Main`.

**Apartado 2 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/model/acciones/decoradores/AccionDecorator.java`
- `src/model/acciones/decoradores/BendecidoPorAtenea.java`
- `src/model/acciones/decoradores/BendecidoPorHermes.java`
- `src/model/acciones/decoradores/MalditoPorHades.java`

---

### Día 4 · State (estados del personaje)

Crear la interfaz `EstadoPersonaje` y los estados concretos: `Activo`, `Herido`, `Maldito`, `Bendecido`, `Petrificado`. Cada estado define `recibirDano()`, `puedeAtacar()` y las transiciones a otros estados. Integrar el estado en `Personaje`. Probar transiciones en `Main`.

**Apartado 3 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/model/estados/EstadoPersonaje.java`
- `src/model/estados/EstadoActivo.java`
- `src/model/estados/EstadoHerido.java`
- `src/model/estados/EstadoMaldito.java`
- `src/model/estados/EstadoBendecido.java`
- `src/model/estados/EstadoPetrificado.java`

Modificar `Personaje.java` para tener un atributo `EstadoPersonaje estado`.

---

### Día 5 · Strategy (estrategias de combate)

Crear la interfaz `EstrategiaCombate` y tres estrategias concretas:

- `EstrategiaBelica` — siempre al ataque máximo.
- `EstrategiaHeretica` — alterna ataques mágicos y debuffs.
- `EstrategiaSalvaje` — ataca si tiene vida alta, huye/se cura si está herido.

**Apartado 1 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/model/estrategias/EstrategiaCombate.java`
- `src/model/estrategias/EstrategiaBelica.java`
- `src/model/estrategias/EstrategiaHeretica.java`
- `src/model/estrategias/EstrategiaSalvaje.java`

---

### Día 6 · Template Method (Enemigo abstracto)

Crear la clase abstracta `Enemigo` con el método plantilla `decidirSiguienteAccion()` que orquesta los pasos:

1. `observarRival()` (común)
2. `elegirAccionBase()` (abstracto, lo implementa cada subclase)
3. `ajustarPorEstrategia()` (delega en la `EstrategiaCombate`)
4. `decorarSegunAtributos()` (común con hooks)

Crear las tres categorías abstractas: `Guerrero`, `Hechicero`, `Bestia`. Cada una sobrescribe `elegirAccionBase()` con la acción típica de su arquetipo.

**Apartado 6 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/model/enemigos/Enemigo.java`
- `src/model/enemigos/Guerrero.java`
- `src/model/enemigos/Hechicero.java`
- `src/model/enemigos/Bestia.java`

---

### Día 7 · Enemigos concretos por panteón

Implementar las **9 clases de enemigos concretos** repartidos en 3 panteones × 3 categorías:

- **Olimpo:** `Hoplita`, `Oraculo`, `Minotauro`.
- **Asgard:** `Berserker`, `Volva`, `Fenrir`.
- **Mictlán:** `AguilaCaballero`, `Tlamatini`, `Ahuizotl`.

Cada uno hereda de su categoría (`Guerrero`, `Hechicero`, `Bestia`) y define atributos propios y mensajes de batalla diferenciados.

**Archivos a crear:** 9 ficheros en
- `src/model/enemigos/concretos/olimpo/`
- `src/model/enemigos/concretos/asgard/`
- `src/model/enemigos/concretos/mictlan/`

---

### Día 8 · Abstract Factory

Crear la interfaz `FabricaPanteon` con `crearGuerrero()`, `crearHechicero()`, `crearBestia()`. Implementar las tres fábricas concretas: `FabricaOlimpo`, `FabricaAsgard`, `FabricaMictlan`.

**Apartado 4 del enunciado. 2 puntos: el más importante. Dedicarle tiempo.**

**Archivos a crear:**
- `src/factories/FabricaPanteon.java`
- `src/factories/FabricaOlimpo.java`
- `src/factories/FabricaAsgard.java`
- `src/factories/FabricaMictlan.java`

---

### Día 9 · Combate, Facade y Main final

Crear `Combate` con el bucle de turnos entre Kairos y un enemigo (sorteo de quién empieza, alternancia, condición de fin). Crear `GameController` como **Facade** que expone:

- `iniciarPartida(nombre, fuerza, resistencia, agilidad)`
- `siguienteCombate()`
- `jugadorSigueVivo()`
- `getPuntuacion()`

Reescribir `Main.java` para que solo hable con `GameController`.

**Apartado 7 del enunciado.** 1 punto.

**Archivos a crear:**
- `src/combate/Combate.java`
- `src/controller/GameController.java`

---

### Día 10 · Comodín

Si vas atrasado, recuperas. Si vas al día:

- Implementar `ConsolaUI` con códigos ANSI: rojo para daño recibido, verde para vida, amarillo para ataques.
- Barras de vida visuales `[████████░░] 80/100`.
- Implementar `Narrativa` con dos líneas de texto al entrar a cada panteón.
- Verificar partidas completas sin bugs.

**Archivos opcionales:**
- `src/util/ConsolaUI.java`
- `src/util/Narrativa.java`

---

### Día 11 · Memoria

Redactar el documento de memoria que pide el apartado 8. Estructura sugerida:

1. **Descripción del juego** — copiar y adaptar de `docs/CONCEPTO_Y_ARQUITECTURA.md`.
2. **Manual de uso** — controles, dinámica del juego, reglas.
3. **Patrones empleados** — uno por uno, con su diagrama de clases. Base teórica en `docs/PATRONES.md`.

Herramientas para diagramas: PlantUML (`@startuml ... @enduml` en texto plano) o draw.io.

**Apartado 8 del enunciado.** 1 punto.

---

### Día 12 · Repaso y entrega

- Revisar todos los archivos: comentarios JavaDoc en clases públicas, indentación consistente, eliminar imports y variables sin usar.
- Verificar que el proyecto compila desde cero (`Project → Clean...`).
- Verificar que `Main` ejecuta una partida completa sin bugs.
- Exportar desde Eclipse: `File → Export → Archive File`. Comprimir todo el proyecto.
- Subir a Blackboard antes del 11/05/2026 a las 15:00.

**Apartado 9 del enunciado.** 1 punto (solo cuenta si al menos otro apartado está correcto).

---

## Reglas para no liarte

1. **Compila después de cada cambio.** No acumules errores.
2. **Si un patrón te bloquea, pásalo.** Mejor saltar al siguiente día y volver luego.
3. **No metas un patrón "porque sí".** Cada uno debe responder a un problema real del enunciado.
4. **Comenta lo que no sea obvio.** Pero no comentes lo trivial (`// suma uno` en `i++`).
5. **Si dudas, pregunta.** Usar el chat para resolver dudas concretas en lugar de pelearte 1h con un import.
