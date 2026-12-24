# TensuraGame

RPG de exploración y combate táctico hecho en Java con [JavaFX](https://openjfx.io/). Proyecto de práctica de POO.

## Requisitos

- Un JDK 17 o superior para iniciar Gradle.
- El juego se compila con JDK 25. Si no está instalado, Gradle lo descarga la primera vez.

## Uso

En Windows usa `gradlew.bat`; en Linux y macOS, `./gradlew`.

| Comando | Qué hace |
| --- | --- |
| `gradlew desktop:run` | Inicia el juego |
| `gradlew build` | Compila todo |
| `gradlew desktop:distZip` | Crea un zip para este sistema en `desktop/build/distributions` (requiere JDK 25 para jugar) |
| `gradlew desktop:jpackage` | Crea un ejecutable con Java incluido en `desktop/build/jpackage` |
| `gradlew clean` | Borra lo compilado |

## Estructura

- `core`: modelo y reglas del juego (personajes, razas, habilidades, ítems). No depende de JavaFX.
- `desktop`: ventana y pantallas en JavaFX.
  - `dev.game.Main`: inicia la aplicación y cambia de pantalla con `setScreen`.
  - `dev.game.gui`: una clase por pantalla; todas implementan `Pantalla`.
  - `src/main/resources/estilos.css`: colores y tamaños de letra.
- `assets`: imágenes del juego. Se cargan con `Recursos`, usando rutas relativas a esta carpeta.

Las versiones de Java y JavaFX se cambian en `gradle.properties`.

## Contribuidores

Ver [CONTRIBUTORS.md](CONTRIBUTORS.md).
