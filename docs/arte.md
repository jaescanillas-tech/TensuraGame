# Arte e imágenes

## Regla del proyecto

TensuraGame es un fangame, sin relación con los autores ni los titulares de la obra que lo inspira. Por eso **no se suben imágenes de la serie**: ni capturas, ni arte oficial, ni dibujos o imágenes de IA que muestren a sus personajes. Cambiarles el color o la pose no los vuelve originales.

Se aceptan imágenes propias, con una licencia que permita usarlas, o generadas con IA a partir de un diseño propio. Toda imagen nueva se anota en la tabla con su origen.

## Imágenes actuales

| Archivo en `assets/imagenes/fondo` | Uso | Fuente editable | Origen |
| --- | --- | --- | --- |
| `FondoTensuraGame.jpg` (1920 x 1080) | Título, opciones y mundo general | `docs/arte/fondo.svg` | Creada por Claude para este proyecto |
| `prueba/Slime.png` (1024 x 1024, transparente) | Creación de personaje y mapa | `docs/arte/slime.svg` | Creada por Claude para este proyecto |
| `Sprite/Slime/SlimeSprite.png` (6 cuadros de 512 x 512, transparente) | Aún sin uso, ver TG-26 | `docs/arte/slime-animacion.svg` | Creada por Claude para este proyecto |

Los SVG se editan con Inkscape o cualquier editor vectorial. Para cambiar una imagen, exporta con el mismo nombre y tamaño; no hay que tocar el código.

## Prompts para generar versiones nuevas

Sirven para Nano Banana u otro generador. Describen los diseños de este juego. No agregues nombres de la serie, de sus personajes ni de estudios de animación, porque el resultado volvería a parecerse a material protegido.

Para el slime, adjunta `Slime.png` como referencia. Así se mantiene igual entre imágenes.

**Fondo**

```
Original fantasy landscape for a tactical RPG title screen, 16:9, 1920x1080.
Twilight sky fading from deep indigo to violet, pink and warm orange, with a thin
crescent moon and a small lilac second moon. Layered purple mountains, a calm lake
reflecting the last sunlight, and a tiny village with glowing windows on its shore,
right of center. On a grassy hill at the far left, a ruined stone watchtower with
ivy and one lit window. Dark pine trees framing both sides, small wildflowers and
fireflies in the foreground. Keep the center simple and uncluttered, because a menu
panel covers it. Painterly digital illustration, soft light.
No characters, no creatures, no text, no logos, no watermark.
```

**Slime**

```
Original game mascot: a chubby violet jelly creature shaped like a wide gumdrop with
a wavy base. Two green leaves sprout from the top of its head. A golden kite-shaped
crystal floats inside its forehead. Big round dark eyes with white highlights, a tiny
smile and pink cheeks. Semi-translucent body, thick dark purple outline, clean 2D
game art, front view, full body, centered, square 1:1.
Plain solid bright green background, no shadow, no text, no watermark.
```

**Hoja de animación** (adjuntando la imagen del slime)

```
Using the attached character with exactly the same design, colors and outline, draw a
jump animation as a sprite sheet: one horizontal row of 6 equal square cells, same
scale and same ground line in every cell. Poses in order: idle, squash down, stretch
up, in the air with surprised eyes, falling, landing squash.
Plain solid bright green background, no grid lines, no text, no watermark.
```

Los generadores suelen no entregar transparencia real. Por eso se pide un fondo verde liso, que luego se quita en un editor antes de guardar como PNG.
