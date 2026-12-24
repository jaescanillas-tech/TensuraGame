# Pantallas y controles

```mermaid
flowchart LR
  T[Título] -->|Nueva partida o ENTER| C[Creación de personaje]
  T -->|Opciones| O[Opciones]
  O -->|ESC| T
  C -->|Iniciar aventura o ENTER| M[Mapa]
  W[Mundo general]:::suelta
  classDef suelta stroke-dasharray: 5 5
```

La pantalla Mundo general (`WorldScreen`) existe, pero nada lleva a ella.

| Pantalla | Clase | Controles |
| --- | --- | --- |
| Título | `TitleScreen` | ENTER nueva partida, ESC salir |
| Opciones | `OptionsScreen` | ESC volver. Las opciones aún no funcionan |
| Creación de personaje | `PantallaCreacionPersonaje` | Escribir el nombre, ENTER confirmar |
| Mapa | `PantallaMapa` | WASD o flechas caminar, clic ir a una casilla, ESPACIO pasar turno |
| Mundo general | `WorldScreen` | ESC salir |

En Título, Opciones y Mundo general, la tecla R vuelve a crear la pantalla; es un atajo de desarrollo.

## Creación de personaje

- La raza está fija en Slime.
- El nombre acepta letras, números y espacios, hasta 14 caracteres. Si queda vacío se usa Rimuru.

## Mapa

- Mide 14 x 14 casillas y el jugador parte en la columna 5, fila 5 (contando desde 0).
- Hay 5 puntos de movimiento (PM) por turno. Cada paso gasta 1 y un clic gasta la distancia hasta la casilla.
- Las casillas verdes están al alcance; la amarilla es la que está bajo el mouse.
- No se puede volver a otra pantalla desde aquí.
