# Batalla de Mitologías

Proyecto de la asignatura **Diseño de Software**.
Juego de combate por turnos en Java por consola, construido alrededor de **siete patrones de diseño GoF**.

## Estado actual

| Día | Tarea | Estado |
|---|---|---|
| 1 | Esqueleto del proyecto | ✅ Completado |
| 2 | Singleton (CalculadorDano) | ⏳ Siguiente |
| 3 | Decorator (acciones decoradas) | ⏸ Pendiente |
| 4 | State (estados del personaje) | ⏸ Pendiente |
| 5 | Strategy (estrategias de combate) | ⏸ Pendiente |
| 6 | Template Method (Enemigo abstracto) | ⏸ Pendiente |
| 7 | Enemigos concretos por panteón | ⏸ Pendiente |
| 8 | Abstract Factory (fábricas) | ⏸ Pendiente |
| 9 | Combate + Facade + Main final | ⏸ Pendiente |
| 10 | Comodín / polish | ⏸ Pendiente |
| 11 | Memoria del proyecto | ⏸ Pendiente |
| 12 | Repaso y entrega | ⏸ Pendiente |

**Entrega:** 11/05/2026 a las 15:00 vía Blackboard.

## Documentación del proyecto

- [`docs/PLAN_Y_TAREAS.md`](docs/PLAN_Y_TAREAS.md) — el plan de 12 días, las tareas día a día y la metodología de trabajo.
- [`docs/PATRONES.md`](docs/PATRONES.md) — teoría de los 7 patrones de diseño con ejemplos de código. Base para la memoria.
- [`docs/CONCEPTO_Y_ARQUITECTURA.md`](docs/CONCEPTO_Y_ARQUITECTURA.md) — concepto del juego (Kairos, panteones, enemigos) y arquitectura de paquetes.

## Cómo ejecutar el proyecto

1. Abrir el proyecto en Eclipse (`File → Open Projects from File System`).
2. Botón derecho en `src/main/Main.java` → `Run As → Java Application`.

Salida esperada en el Día 1:

```
=== BATALLA DE MITOLOGIAS ===

Heroe creado: Kairos [Vida: 100/100]
Accion disponible: ataque físico (dano base 10)
Tras recibir 15 de dano: Kairos [Vida: 85/100]
```

## Estructura de paquetes objetivo

```
src/
├── main/                          → Main, punto de entrada
├── controller/                    → GameController (Facade)
├── model/
│   ├── personaje/                 → Personaje, Kairos
│   ├── enemigos/                  → Enemigo abstracto + concretos por panteón
│   ├── acciones/                  → Acción, acciones básicas y decoradores
│   ├── estrategias/               → EstrategiaCombate y concretas
│   └── estados/                   → EstadoPersonaje y concretos
├── factories/                     → FabricaPanteon y concretas
├── combate/                       → Combate, CalculadorDano (Singleton)
└── util/                          → ConsolaUI, Narrativa
```
