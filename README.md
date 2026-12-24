# TensuraGame

[![CI](../../actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)

RPG de exploración y combate táctico hecho en Java con [JavaFX](https://openjfx.io/). Proyecto de práctica de POO, en etapa alfa: se puede crear un personaje y recorrer un mapa por turnos; el combate todavía no existe.

## Inicio rápido

Necesitas un JDK 17 o superior para iniciar Gradle. El JDK 25 que usa el juego se descarga solo.

| Sistema | Comando |
| --- | --- |
| Windows (PowerShell) | `.\gradlew.bat desktop:run` |
| Linux y macOS | `./gradlew desktop:run` |

Si aparece un error de `JAVA_HOME`, revisa la [guía de desarrollo](docs/desarrollo.md#problemas-frecuentes).

## Documentación

- [Guía de desarrollo](docs/desarrollo.md): instalar, ejecutar, empaquetar y contribuir.
- [Arquitectura](docs/arquitectura.md): módulos, pantallas y cómo agregar una nueva.
- [Modelo del juego](docs/modelo.md): personajes, razas, habilidades e ítems.
- [Pantallas y controles](docs/pantallas.md)
- [Pruebas y CI/CD](docs/pruebas-y-ci.md)
- [Decisiones pendientes](docs/decisiones-pendientes.md): licencia, nombres e historial, para revisión del autor
- [Arte e imágenes](docs/arte.md): origen, reglas y prompts
- [Backlog](docs/backlog.md) y [roadmap](docs/roadmap.md)

## Aviso

Es un fangame sin fines comerciales, hecho para aprender. No está afiliado ni respaldado por los autores o titulares de la obra que lo inspira. Las imágenes son originales; antes de agregar otras, lee [Arte e imágenes](docs/arte.md).

## Licencia

Aún no definida; hay una [propuesta](docs/decisiones-pendientes.md#1-licencia-del-código) para que la revise el autor.

## Contribuidores

Ver [CONTRIBUTORS.md](CONTRIBUTORS.md).
