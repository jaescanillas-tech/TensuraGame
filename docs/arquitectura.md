# Arquitectura

El proyecto tiene dos módulos. La dependencia va en un solo sentido: `desktop` usa a `core`, y `core` no sabe que existe una interfaz gráfica.

```mermaid
flowchart LR
  desktop["desktop<br/>ventana y pantallas (JavaFX)"] --> core["core<br/>modelo y reglas"]
  assets["assets<br/>imágenes"] --> desktop
```

## core

| Paquete | Contenido |
| --- | --- |
| `dev.game.modelo.entidades` | `Personaje` (abstracta), `Jugador`, `Enemigo` |
| `dev.game.modelo.habilidades` | `Habilidad` (abstracta), `HabilidadFisica`, `CatalogoHabilidades` |
| `dev.game.modelo.Items` | `Item`, `DropItem` |
| `dev.game.modelo.enums` | Razas, rangos, elementos, disciplinas y efectos |
| `dev.game.sistema` | `GenerarEnemigos`; `GestorCombate` y `VozDelMundo` están vacías |

El detalle está en [Modelo del juego](modelo.md).

## desktop

| Clase | Responsabilidad |
| --- | --- |
| `Main` | Abre la ventana, cambia de pantalla con `setScreen` y avisa las teclas |
| `Pantalla` | Interfaz que implementan todas las pantallas |
| `GameViewport` | Escala el mundo virtual de 1280 x 720 a la ventana sin deformarlo |
| `Recursos` | Carga imágenes y estilos por su ruta dentro de `assets` |
| `estilos.css` | Colores y tamaños de letra |

### Cómo funciona una pantalla

1. `Main.setScreen(nueva)` llama a `alOcultar()` en la pantalla anterior.
2. Coloca `getRaiz()` de la nueva en la ventana y llama a `alMostrar()`.
3. Cada tecla llega una sola vez a `alPresionarTecla`, aunque se mantenga presionada. Devolver `true` indica que la pantalla la usó.

La mayoría de las pantallas usa controles de JavaFX. `PantallaMapa` es distinta: dibuja en un `Canvas` con un `AnimationTimer`, que se detiene en `alOcultar()`.

### Agregar una pantalla

1. Crea en `dev.game.gui` una clase que implemente `Pantalla`.
2. Arma su contenido dentro de un `GameViewport` con coordenadas de 1280 x 720 y agrégale la clase de estilo `pantalla`.
3. Muéstrala con `game.setScreen(new MiPantalla(...))`.
4. Agrega una prueba funcional con `JuegoDePrueba`.

## Decisiones

| Decisión | Motivo |
| --- | --- |
| JavaFX en lugar de libGDX | Objetivo de la migración de diciembre de 2026 |
| Java 25 y JavaFX 25 | Son las versiones LTS; JavaFX 25 exige JDK 23 o superior |
| Se mantiene Gradle | Ya estaba configurado y descarga el JDK que falte |
| JavaFX se declara a mano, sin el plugin `javafxplugin` | El plugin no publica versiones desde 2023 |
| Módulos de Java (`module-info.java`) | JavaFX los requiere para ejecutarse sin advertencias y permiten empaquetar con `jpackage` |
