# Backlog

Rescatado del código, sus comentarios y el historial de Git al 24 de diciembre de 2026.

- **Prioridad:** es una propuesta, por ajustar con el equipo. Alta = bloquea el juego básico.
- **Origen:** dónde está la evidencia. "Análisis" significa que no estaba escrito y surgió al revisar el proyecto.

## Hecho

- Modelo base: personajes, 28 razas, habilidades físicas, ítems y rangos de enemigos.
- Generación de enemigos con rango al azar.
- Pantallas de título, opciones (solo visual), creación de personaje y mapa.
- Mapa isométrico con puntos de movimiento, cámara y control por teclado y mouse.
- Migración de libGDX a JavaFX, con Java 25 y Gradle 9.9.
- Arte original en reemplazo de las imágenes de la serie.
- Pruebas unitarias y funcionales, CI/CD y documentación.

## Combate

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-01 | Que el daño descuente vida, sin bajar de 0, y saber si un personaje fue derrotado | Alta | `Personaje.recibirDano` vacío |
| TG-02 | Que las habilidades gasten estamina y magicura, y no se puedan usar sin recursos | Alta | `consumirEstamina` y `consumirMagicura` vacíos |
| TG-03 | Implementar `Habilidad.ejecutar`: validar, cobrar el costo y aplicar el efecto | Alta | Método vacío |
| TG-04 | Combate por turnos en `GestorCombate` | Alta | Clase vacía |
| TG-05 | Pantalla de combate | Alta | Título: "combate tactico" |
| TG-06 | Definir si `danoFisico` participa en el cálculo: hoy se guarda, pero no se usa | Media | `HabilidadFisica.aplicarEfecto` |
| TG-07 | Dar habilidades a los enemigos: hoy no tienen ninguna | Media | `Enemigo` |
| TG-08 | Habilidades mágicas y afinidad elemental | Media | `Elementos`, `DiciplinaHabilidad`, `afinidad` |
| TG-09 | Efectos de estado con duración | Baja | `EfectosEstado`, sin uso |

## Personaje y progresión

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-10 | Elegir raza al crear el personaje | Alta | Existía en `CharacterCreationScreen` (commit `a245624`) con 5 razas; hoy es fija |
| TG-11 | Elegir género y color, y guardarlos en el modelo | Baja | Misma pantalla anterior; Slime sin género |
| TG-12 | Mostrar descripción y habilidades de cada raza | Media | Misma pantalla: "Pendiente de programar" |
| TG-13 | Evolución del personaje | Media | `evolucionar` vacío, `reqEvolucion` |
| TG-14 | Clasificar las razas en código: jugables, desbloqueables y de enemigos | Media | Comentarios de `Razas` |
| TG-15 | Sortear la subespecie al elegir licántropo | Baja | Comentario de `Razas`: "Para player = random sub raze" |

## Mundo, ítems y economía

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-16 | Colocar enemigos en el mapa e iniciar combate al encontrarlos | Alta | `GenerarEnemigos` no se usa en el juego |
| TG-17 | Inventario con capacidad máxima | Media | `capInventario`, comentario de `WorldScreen` |
| TG-18 | Entregar los drops al vencer, usando el bono del rango y la suerte | Media | `bonoDrop` y `suerte` sin uso |
| TG-19 | Tablas de drops por raza | Media | Solo el Goblin tiene una, "de prueba" |
| TG-20 | NPC y misiones | Baja | Comentario de `WorldScreen` |
| TG-21 | Mensajes de la Voz del Mundo | Baja | `VozDelMundo` vacía |
| TG-22 | Usar o eliminar `RangoPeligro` | Baja | Enum sin uso |

## Interfaz

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-23 | Opciones reales: volumen, pantalla completa y controles | Media | `OptionsScreen`: "pendiente" |
| TG-24 | Volver al título o pausar desde el mapa | Media | Análisis |
| TG-25 | Integrar `WorldScreen` al flujo o eliminarla | Media | Nada lleva a ella |
| TG-26 | Animar al slime | Baja | `SlimeSprite.png` ya está lista, con 6 cuadros; falta usarla |
| TG-27 | Sonido y música | Baja | Opción de volumen |

## Errores y deuda técnica

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-28 | `mostrarEstadisticas` muestra la vida como máxima / actual, al revés que la estamina y la magicura | Baja | `Jugador` y `Enemigo` |
| TG-29 | Mover las reglas del mapa (PM, límites, alcance) de `PantallaMapa` a `core`, para reutilizarlas en combate | Media | Análisis |
| TG-30 | Corregir nombres: `DiciplinaHabilidad`, `Vapiro`, `treant`, paquete `Items`, `calculardrop` | Baja | Análisis |

## Proyecto

| ID | Tarea | Prioridad | Origen |
| --- | --- | --- | --- |
| TG-31 | Decidir qué hacer con los nombres de la serie (título, "Rimuru") antes de publicar una versión. Las imágenes ya se reemplazaron | Alta | [Decisión 3](decisiones-pendientes.md#3-nombres-tomados-de-la-serie) |
| TG-32 | Elegir las licencias del código y de las imágenes; decide el autor | Media | [Decisiones 1 y 2](decisiones-pendientes.md) |
| TG-33 | Unificar la versión: el título dice "Alpha 1.2" y `gradle.properties` dice 1.0.0 | Media | `TitleScreen` |
| TG-34 | Guardar y cargar partida | Media | Análisis |
