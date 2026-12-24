# Modelo del juego

Describe lo que el código hace hoy. Lo que falta está en el [backlog](backlog.md).

```mermaid
classDiagram
  class Personaje {
    <<abstract>>
    aprenderHabilidad()
    recibirDano()
    consumirEstamina()
    consumirMagicura()
    evolucionar()
  }
  class Habilidad {
    <<abstract>>
    aplicarEfecto()
    ejecutar()
  }
  Personaje <|-- Jugador
  Personaje <|-- Enemigo
  Personaje --> Razas
  Personaje o-- Habilidad
  Habilidad <|-- HabilidadFisica
  Enemigo --> RangoEnemigos
  Enemigo *-- DropItem
  DropItem --> Item
```

## Personajes

Todo personaje toma de su raza la vida, estamina, magicura, ataque y defensa base, y comienza con los recursos llenos. Hay 28 razas en `Razas`, agrupadas por comentarios en principales, licántropos, mascotas y enemigos, desbloqueables y no desbloqueables. Esa clasificación aún no existe en el código.

**Jugador** comienza con 0 de dinero, 10 de destreza, 20 espacios de inventario, 0 de suerte y tres habilidades: Golpe comun, Golpe Fuerte y Golpe Rapido.

**Enemigo** multiplica las estadísticas de su raza según su rango. `GenerarEnemigos` sortea el rango:

| Rango | Multiplicador | Probabilidad | Bono de drop |
| --- | --- | --- | --- |
| Comun | x1,0 | 91 % | 0,0 |
| Raro | x1,2 | 4 % | 0,2 |
| Mutado | x1,5 | 4 % | 0,5 |
| Lider | x1,8 | 1 % | 0,8 |

El multiplicador se aplica a vida, ataque y defensa. El bono de drop está definido, pero todavía no se usa.

## Habilidades

El daño físico se calcula así, con un mínimo de 1:

```
daño = ataque físico del atacante x multiplicador de la habilidad - defensa física del objetivo
```

| Habilidad | Estamina | Multiplicador |
| --- | --- | --- |
| Golpe comun | 10 | x1,0 |
| Golpe Fuerte | 20 | x1,2 |
| Golpe Rapido | 15 | x0,8 |

El cálculo funciona, pero el daño aún no descuenta vida ni la habilidad gasta estamina, porque esos métodos de `Personaje` están vacíos. Los elementos, las disciplinas y los efectos de estado están definidos como datos, sin comportamiento.

## Ítems y drops

Un `DropItem` une un ítem con su probabilidad y una cantidad máxima y mínima, en ese orden. Hoy solo el Goblin tiene un drop: una espada de prueba.
