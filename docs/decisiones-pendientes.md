# Decisiones pendientes

Para **Javier Escanillas**, autor original y titular del proyecto. Nada de lo que sigue está vigente: son propuestas con sus consideraciones, y la decisión es tuya. Puedes aceptarlas, cambiarlas o descartarlas.

| # | Decisión | Propuesta | ¿Cuándo? |
| --- | --- | --- | --- |
| 1 | Licencia del código | MIT | Antes de aceptar aportes de más personas |
| 2 | Licencia de las imágenes | CC BY-NC 4.0 | Junto con la anterior |
| 3 | Nombres tomados de la serie | Cambiarlos por propios | Antes de publicar una versión |
| 4 | Imágenes antiguas en el historial de Git | Borrarlas si vas a difundir el juego | Antes de publicar una versión |

Este documento es una orientación técnica, no asesoría legal.

## 1. Licencia del código

**Situación actual.** El repositorio no tiene licencia. Que sea público permite verlo y hacer un fork en GitHub, pero no da permiso general para usar, modificar o distribuir el código. Los derechos son tuyos.

| Opción | Qué permite | Considera |
| --- | --- | --- |
| **MIT** (propuesta) | Usar, modificar y distribuir el código, manteniendo tu nombre | Corta y conocida. También permite el uso comercial y versiones cerradas |
| GPL-3.0 | Lo mismo, pero quien distribuya una versión modificada debe publicar su código | Mejor si quieres que las mejoras sigan siendo abiertas |
| Sin licencia | Nada más que verlo y hacer un fork en GitHub | Válido si prefieres no decidir todavía |

- Una prohibición de uso comercial en el código haría que dejara de ser código abierto, y no protege frente a los titulares de la serie.
- Lo que ya se publicó con una licencia abierta sigue disponible con ella para quien lo recibió, aunque después la cambies.
- La licencia solo cubre lo creado para este proyecto. JavaFX y las demás dependencias mantienen las suyas.

**Para aprobar MIT:** copia el texto del final de este documento en un archivo `LICENSE` en la raíz del repositorio. Revisa antes que tu nombre esté escrito como quieres.

## 2. Licencia de las imágenes

| Opción | Qué permite |
| --- | --- |
| **CC BY-NC 4.0** (propuesta) | Compartir y adaptar con crédito, sin uso comercial |
| CC BY 4.0 | Lo mismo, incluido el uso comercial |
| CC0 | Usarlas sin condiciones |

- Las imágenes actuales las generó Claude, una IA. En varios países no está claro que ese tipo de imágenes tenga derechos de autor, así que la licencia podría no ser exigible.
- Si prefieres arte propio o de otra persona, puedes reemplazarlas; las instrucciones están en [Arte e imágenes](arte.md).

**Para aprobarla:** agrega a `docs/arte.md` la frase "Las imágenes se distribuyen bajo CC BY-NC 4.0" con el enlace <https://creativecommons.org/licenses/by-nc/4.0/deed.es>.

## 3. Nombres tomados de la serie

Ninguna licencia que elijas da permiso sobre la serie, sus personajes o sus nombres: eso solo lo pueden autorizar sus titulares. Que el juego sea gratuito reduce el conflicto, pero no equivale a un permiso.

Hoy provienen de la serie, o la aluden:

- El nombre del juego y del repositorio.
- "Rimuru", el nombre por defecto del personaje.
- La clase `VozDelMundo`, que está vacía.

| Opción | Considera |
| --- | --- |
| **Usar nombres propios** (propuesta) | El juego pasa a ser una obra inspirada en el género. Es lo que más reduce el riesgo al publicarlo |
| Mantenerlos como fangame | Conserva la identidad actual, pero los titulares podrían pedir retirarlo |

Las razas como slime, goblin, orco o elfo son comunes en la fantasía y no requieren cambios.

## 4. Imágenes antiguas en el historial de Git

Las tres imágenes con personajes o escenas de la serie ya no están en el proyecto, pero siguen en los commits anteriores.

| Opción | Considera |
| --- | --- |
| **Reescribir el historial** (propuesta si vas a difundir el juego) | Cambia los identificadores de los commits: hay que hacerlo en ambos repositorios y volver a clonar. GitHub puede conservar copias por un tiempo |
| Dejarlo como está | Sin trabajo adicional, pero las imágenes siguen accesibles |

## Al fusionar este trabajo

- **No aprueba ninguna de estas decisiones.** La licencia solo rige cuando exista el archivo `LICENSE`.
- **No subas una etiqueta `v*` todavía.** Publica los ejecutables de inmediato, y conviene resolver antes los puntos 1 al 4.
- La estructura cambió: las pantallas están en `desktop` y usan JavaFX. Lo que tengas pendiente en libGDX debe pasarse a mano. Comienza por la [guía de desarrollo](desarrollo.md).
- El orden del [backlog](backlog.md) y del [roadmap](roadmap.md) también es una propuesta.

## Texto propuesto para LICENSE

```
MIT License

Copyright (c) 2026 Javier Escanillas

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
